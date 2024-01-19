import { Component } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { Images } from '../../../core/models/classes/images';
import { AuthService } from '../../../core/services/auth.service';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-reset-password',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './reset-password.component.html',
  styleUrl: './reset-password.component.css',
})
export class ResetPasswordComponent {
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;

  resetPassword!: FormGroup;
  constructor(
    private _fb: FormBuilder,
    private _image: Images,
    private _authService: AuthService,
    private _route: Router,
    private toaser: ToastrService
  ) {
    this.resetPassword = this._fb.group({
      newPassword: [, [Validators.required]],
      confirmNewPassword: [, [Validators.required]],
    });
  }

  resetNewPassword() {
    if (this.resetPassword.valid) {
      if (
        this.resetPassword.value.newPassword ==
        this.resetPassword.value.confirmNewPassword
      ) {
        this._authService.resetPassword(this.resetPassword.value).subscribe({
          next: (res) => {
            if (res) {
              this._route.navigate(['/signin']);
              this.toaser.success(
                'Password Reset Successful',
                'Congratulations! You have successfully reset your password'
              );
            }
          },
          error: (err) => {
            this.toaser.error(
              'Sorry',
              'An error happen when resetting your password'
            );
          },
        });
      }
    }
  }
}
