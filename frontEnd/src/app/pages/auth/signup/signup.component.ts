import { Component } from '@angular/core';
import {
  ReactiveFormsModule,
  FormGroup,
  FormBuilder,
  Validators,
} from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { ToastrService } from 'ngx-toastr';
import { Images } from '../../../core/models/classes/images';
import { Data } from '../../../core/models/classes/data';
import { LoaderComponent } from '../../../shared/reusableComponents/loader/loader.component';

@Component({
  selector: 'app-signup',
  standalone: true,
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.css',
  imports: [RouterLink, ReactiveFormsModule, LoaderComponent],
})
export class SignupComponent {
  // Signin Images
  googleImg: string = this._image.googleImg;
  facabookImg: string = this._image.facabookImg;
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;
  loader: boolean = false;
  // Getting form value and making them required
  signUpDetails: FormGroup;

  constructor(
    private _fb: FormBuilder,
    private _authService: AuthService,
    private toastr: ToastrService,
    private _router: Router,
    private _image: Images,
    private _data: Data
  ) {
    this.signUpDetails = this._fb.group({
      fullName: [, [Validators.required]],
      phoneNumber: [, [Validators.required]],
      email: [, [Validators.email, Validators.required]],
      password: [
        ,
        [
          Validators.required,
          Validators.minLength(8),
          Validators.maxLength(36),
          Validators.pattern(/^(?=.*[a-zA-Z])(?=.*\d)[a-zA-Z\d@$!%*?&]{8,}$/),
        ],
      ],
      confirmPassword: [
        ,
        [
          Validators.required,
          Validators.minLength(8),
          Validators.maxLength(36),
        ],
      ],
    });
  }

  // Function for submitting form details
  signUp() {
    if (this.signUpDetails.valid) {
      // Checking if password marches = true then data is been passed to the backend
      if (
        this.signUpDetails.value.password ==
        this.signUpDetails.value.confirmPassword
      ) {
        this.loader = true;
        setTimeout(() => {
          this.loader = false;
          this._authService.signUp(this.signUpDetails.value).subscribe({
            next: (res) => {
              if (res) {
                const token = res.data.token;
                this.toastr.success(
                  this._data.thankYouCheckMail,
                  this._data.verifyYourMail
                );
                sessionStorage.setItem('token', token);
                this._router.navigate(['/signin']);
                this.signUpDetails.reset();
              }
            },
            error: (err) => {
              this.toastr.error(err.error.status.message.error);
            },
          });
        }, 3000);
      } else {
        this.toastr.error(
          this._data.checkPassword,
          this._data.passwordNonMatch
        );
      }
    }
  }
}
