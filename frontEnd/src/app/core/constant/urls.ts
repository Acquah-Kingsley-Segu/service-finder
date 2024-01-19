import { environment } from '../../../environments/environment';

export class URLS {
  private api = environment.baseApiUrl;
  // Auth Urls
  register: string = `${this.api}/auth/register`;

  login: string = `${this.api}/auth/login`;

  verifyEmail: string = `${this.api}/users/forgot-password`;

  verifyToken: string = `${this.api}/users/password-reset`;

  resetPassword: string = `${this.api}/users/password-reset`;
}
