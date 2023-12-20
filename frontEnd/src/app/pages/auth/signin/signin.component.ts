import { Component } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-signin',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './signin.component.html',
  styleUrl: './signin.component.css',
})
export class SigninComponent {
  googleImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/google.png';
  facabookImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/facebook%20.png';
  mainLogo: String =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/logo.png';
  signUpImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/signup.png';
  // Getting form value and making them required
  signInDetails: FormGroup;
  constructor(private _fb: FormBuilder, private toastr: ToastrService) {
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
  signUp() {
    if (this.signInDetails.valid) {
      this.toastr.success('You are welcome Back');
      this.signInDetails.reset();
    } else {
      this.toastr.error('sorry');
    }
  }
}
