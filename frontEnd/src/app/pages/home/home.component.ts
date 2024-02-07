import { Component } from '@angular/core';
import { NavbarComponent } from '../../shared/reusableComponents/navbar/navbar.component';
import { ServiceItemComponent } from '../../shared/reusableComponents/service-item/service-item.component';
import { ReactiveFormsModule, FormBuilder, FormGroup } from '@angular/forms';
import { Images } from '../../core/models/classes/images';
import { FaqItemComponent } from '../../shared/reusableComponents/faq-item/faq-item.component';
import { CarouselComponent } from '../../shared/reusableComponents/carousel/carousel.component';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [
    NavbarComponent,
    ServiceItemComponent,
    ReactiveFormsModule,
    FaqItemComponent,
    CarouselComponent,
  ],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css',
})
export class HomeComponent {
  // Images used on the Home Page
  mainLogo = this._images.mainLogo;
  heroingImg = this._images.heroingImg;
  shapeImg = this._images.shapeImg;
  ratingImg = this._images.ratingImg;
  faqImg = this._images.faqImg;

  // Toggling between Pro & Customer
  onPro: boolean = false;
  onCustomer: boolean = true;

  onChange() {
    this.onPro = !this.onPro;
    this.onCustomer = !this.onCustomer;
  }

  // Getting form values
  heroSearch!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private _images: Images,
    private _authService: AuthService
  ) {
    this.heroSearch = this.fb.group({
      search: [''],
    });
  }

  // Search Function
  onSearch() {
    if (this.heroSearch.valid) {
      // put login here
    }
  }

  isLoggedIn(): boolean {
    return !!this._authService.getToken();
  }
}
