import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators,
} from '@angular/forms';
import { ToastrService } from 'ngx-toastr';
import { Title } from '@angular/platform-browser';

@Component({
  selector: 'app-signup',
  standalone: true,
  imports: [RouterLink, ReactiveFormsModule],
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.css',
})
export class SignupComponent {
  // Signin Images
  googleImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/google.png';
  facabookImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/facebook%20.png';
  mainLogo: String =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/logo.png';
  signUpImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/signup.png';

  // Getting form value and making them required
  userDetailsOne: FormGroup;
  constructor(private _fb: FormBuilder, private toastr: ToastrService) {
    this.userDetailsOne = this._fb.group({
      fullName: [, Validators.required],
      phoneNumber: [, Validators.required],
      email: [, [Validators.email, Validators.required]],
      password: [
        ,
        [
          Validators.required,
          Validators.minLength(6),
          Validators.maxLength(36),
        ],
      ],
      confirmPassword: [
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
  submit() {
    if (this.userDetailsOne.valid) {
      // Checking if password marches = true then data is been passed to the backend
      if (
        this.userDetailsOne.value.password ==
        this.userDetailsOne.value.confirmPassword
      ) {
        this.toastr.success(
          'Thank you for registering. Kindly check your email for a link to verify your account.',
          'Verify your email'
        );
        console.log(this.userDetailsOne.value);
        this.userDetailsOne.reset();
      } else {
        this.toastr.error('Check Your Password', 'Password does not march');
      }
    } else {
      console.error('sorry');
    }
  }
}
