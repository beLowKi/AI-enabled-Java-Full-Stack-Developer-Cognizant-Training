import { Component, inject } from '@angular/core';
import {
  FormsModule,
  ReactiveFormsModule,
  Validators,
  FormBuilder,
} from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Auth } from '../../services/auth';

@Component({
  imports: [ReactiveFormsModule, CommonModule, RouterLink, FormsModule],
  selector: 'app-login-page',
  styleUrl: './login-page.css',
  templateUrl: './login-page.html',
})
export class LoginPage {
  private fb = inject(FormBuilder);
  private router = inject(Router);
  auth = inject(Auth);

  loginForm = this.fb.group({
    email: [null, [Validators.required]],
    password: [null, [Validators.required, Validators.minLength(6)]],
  });

  get email() {
    return this.loginForm.get('email');
  }

  get password() {
    return this.loginForm.get('password');
  }

  onSubmitHandler() {
    // console.log(JSON.stringify(this.loginForm.value, null, 2));
    this.auth
      .login(this.loginForm.value.email!, this.loginForm.value.password!)
      .subscribe((res: any) => {
        console.log(res);
        localStorage.setItem('token', res.token);
        this.router.navigate(['']);
      });
  }
}
