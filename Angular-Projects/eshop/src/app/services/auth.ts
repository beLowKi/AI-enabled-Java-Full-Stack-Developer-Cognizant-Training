import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Router } from '@angular/router';
import { Observable } from 'rxjs';

@Service()
export class Auth {
  http = inject(HttpClient);
  router = inject(Router);

  isLoggedIn() {
    return !!localStorage.getItem('token');
  }

  login(username: string, password: string): Observable<Response> {
    return this.http.post<Response>('https://fakestoreapi.com/auth/login', { username, password });
  }

  logout() {
    localStorage.removeItem('token');
    void this.router.navigate(['/'])
  }
  
  register(username: string, email: string, password: string): Observable<Response> {
    return this.http.post<Response>('https://fakestoreapi.com/users', {
      username,
      email,
      password,
    });
  }
}
