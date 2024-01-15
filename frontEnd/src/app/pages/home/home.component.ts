import { Component, Input, OnInit } from '@angular/core';
import { NavbarComponent } from '../../shared/reusableComponents/navbar/navbar.component';
import { ServiceItemComponent } from '../../shared/reusableComponents/service-item/service-item.component';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators,
} from '@angular/forms';
import { Images } from '../../core/models/classes/images';
import { FaqItemComponent } from '../../shared/reusableComponents/faq-item/faq-item.component';
import { Data } from '../../core/models/classes/data';
import { CarouselComponent } from '../../shared/reusableComponents/carousel/carousel.component';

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

  constructor(private fb: FormBuilder, private _images: Images) {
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
}
