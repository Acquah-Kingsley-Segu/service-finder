import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { ActivatedRoute, Route, Router, RouterLink } from '@angular/router';
import { Images } from '../../../core/models/classes/images';
import { AuthService } from '../../../core/services/auth.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-forgot-password',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './forgot-password.component.html',
  styleUrl: './forgot-password.component.css',
})
export class ForgotPasswordComponent {
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;

  forgetPassword!: FormGroup;

  constructor(
    private _image: Images,
    private _fb: FormBuilder,
    private _authService: AuthService,
    private toaster: ToastrService
  ) {
    this.forgetPassword = this._fb.group({
      email: [, [Validators.email, Validators.required]],
    });
  }

  verifyNewEmail() {
    if (this.forgetPassword.valid) {
      this._authService.forgetPassword(this.forgetPassword.value).subscribe({
        next: (res) => {
          this.toaster.success(
            'Check your Email account, a verification link has been sent'
          );
          this.forgetPassword.reset();
        },
        error: (err) => {
          this.toaster.error('Sorry');
        },
      });
    }
  }
}
