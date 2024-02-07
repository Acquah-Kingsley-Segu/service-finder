import { Component } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { AuthService } from '../../../core/services/auth.service';
import { Images } from '../../../core/models/classes/images';
import { Data } from '../../../core/models/classes/data';
import { LoaderComponent } from '../../../shared/reusableComponents/loader/loader.component';

@Component({
  selector: 'app-signin',
  standalone: true,
  templateUrl: './signin.component.html',
  styleUrl: './signin.component.css',
  imports: [ReactiveFormsModule, RouterLink, LoaderComponent],
})
export class SigninComponent {
  googleImg: string = this._image.googleImg;
  facabookImg: string = this._image.facabookImg;
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;

  loader: boolean = false;

  // Getting form value and making them required
  signInDetails: FormGroup;
  constructor(
    private _fb: FormBuilder,
    private toastr: ToastrService,
    private _authService: AuthService,
    private _image: Images,
    private _data: Data,
    private _route: Router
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
      this.loader = true;
      setTimeout(() => {
        this.loader = false;
        this._authService.signin(this.signInDetails.value).subscribe({
          next: (res) => {
            if (res) {
              this.toastr.success(this._data.welcomeBack);
              const token = res.data.token;
              sessionStorage.setItem('token', token);
              this._route.navigate(['/']);
              this.signInDetails.reset();
            }
          },
          error: (err) => {
            this.toastr.error(err.error.status.message);
          },
        });
      }, 3000);
    }
  }
}
