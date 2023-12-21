import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { URLS } from '../constant/urls';
import { BehaviorSubject, Observable } from 'rxjs';
import { Signup } from '../models/interface/signup';
import { Signin } from '../models/interface/signin';
import { DataResponse } from '../models/interface/data-response';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private tokenSubject = new BehaviorSubject<string | null>(null);
  constructor(private _http: HttpClient, private _urls: URLS) {}

  signUp(data: Signup): Observable<DataResponse> {
    return this._http.post<DataResponse>(this._urls.register, data);
  }

  signin(data: Signin): Observable<DataResponse> {
    return this._http.post<DataResponse>(this._urls.login, data);
  }

  getToken() {
    return localStorage.getItem('token');
  }
  loggedIn() {
    return this.getToken();
  }
}
