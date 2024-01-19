import { Component } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { AuthService } from '../../../core/services/auth.service';
import { Images } from '../../../core/models/classes/images';
import { Data } from '../../../core/models/classes/data';

@Component({
  selector: 'app-signin',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './signin.component.html',
  styleUrl: './signin.component.css',
})
export class SigninComponent {
  googleImg: string = this._image.googleImg;
  facabookImg: string = this._image.facabookImg;
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;

  // Getting form value and making them required
  signInDetails: FormGroup;
  constructor(
    private _fb: FormBuilder,
    private toastr: ToastrService,
    private _authService: AuthService,
    private _image: Images,
    private _data: Data
  ) {
    this.signInDetails = this._fb.group({
      email: [, [Validators.email, Validators.required]],
      password: [
        ,
        [
          Validators.required,
          Validators.minLength(6),
          Validators.maxLength(36),
        ],
      ],
    });
  }

  // Function for submitting form details
  signIn() {
    if (this.signInDetails.valid) {
      this._authService.signin(this.signInDetails.value).subscribe({
        next: (res) => {
          if (res) {
            const token = res.response.data.token;
            this.toastr.success(this._data.welcomeBack);
            sessionStorage.setItem('token', token);
            this.signInDetails.reset();
          }
        },
        error: (err) => {
          this.toastr.error(err.error.status.message);
        },
      });
    }
  }
}
