import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Images } from '../../../core/models/classes/images';
import { AuthService } from '../../../core/services/auth.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-validate-token',
  standalone: true,
  imports: [],
  templateUrl: './validate-token.component.html',
  styleUrl: './validate-token.component.css',
})
export class ValidateTokenComponent {
  mainLogo: String = this._image.mainLogo;
  signUpImg: string = this._image.signUpImg;
  loading: boolean = true;
  constructor(
    private _activatedroute: ActivatedRoute,
    private _image: Images,
    private _authService: AuthService,
    private route: Router,
    private toaster: ToastrService
  ) {}

  token!: string;
  ngOnInit(): void {
    const params = this._activatedroute.snapshot.queryParams;
    this.token = params['token'];

    setTimeout(() => {
      this._authService.verifyToken(this.token).subscribe({
        next: (res) => {
          this.route.navigate(['/resetpassword']);
          this.toaster.success(
            'Thank you for verifing',
            'Please reset your password'
          );
        },
        error: (err) => {
          this.route.navigate(['/forgotpassword']);
          this.toaster.warning(
            'Sorry Your Token is Invalid',
            'Please send your email for another Link to confirm'
          );
        },
      });
      this.loading = false;
    }, 3000);
  }
}
