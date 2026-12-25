import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { IUser } from '../../models/user';
import { Auth } from '../../services/auth';

@Component({
  imports: [CommonModule, RouterLink, FormsModule],
  selector: 'app-register-page',
  styleUrl: './register-page.css',
  templateUrl: './register-page.html',
})
export class RegisterPage {
  auth = inject(Auth);

  userModel: IUser = {
    firstName: 'John',
    email: 'john@example.com',
    mobile: '123456678',
    password: 'password123',
  };

  onSubmitHandler() {
    this.auth
      .register(this.userModel.firstName, this.userModel.email, this.userModel.password)
      .subscribe((res) => {
        console.log(JSON.stringify(res));
      });
  }
}
