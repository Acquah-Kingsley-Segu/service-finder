import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { URLS } from '../constant/urls';
import { BehaviorSubject, Observable } from 'rxjs';
import { Signup } from '../models/interface/signup';
import { Signin } from '../models/interface/signin';
import { DataResponse } from '../models/interface/data-response';
import { ResetPassword } from '../models/interface/reset-password';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  constructor(
    private _http: HttpClient,
    private _urls: URLS,
    private _route: Router
  ) {}

  signUp(data: Signup): Observable<DataResponse> {
    return this._http.post<DataResponse>(this._urls.register, data);
  }

  signin(data: Signin): Observable<DataResponse> {
    return this._http.post<DataResponse>(this._urls.login, data);
  }

  forgetPassword(data: string) {
    return this._http.post(this._urls.verifyEmail, data);
  }

  verifyToken(token: string): Observable<string> {
    return this._http.get<string>(`${this._urls.verifyToken}` + `/${token}`);
  }

  resetPassword(data: ResetPassword) {
    return this._http.post(this._urls.resetPassword, data);
  }

  getToken() {
    return sessionStorage.getItem('token');
  }

  logOut() {
    sessionStorage.clear();
    this._route.navigate(['/signin']);
  }
}
