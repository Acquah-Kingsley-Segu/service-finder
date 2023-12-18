import { Component, Input } from '@angular/core';
import { Images } from '../../../core/models/classes/images';

@Component({
  selector: 'app-carousel-item',
  standalone: true,
  imports: [],
  templateUrl: './carousel-item.component.html',
  styleUrl: './carousel-item.component.css',
})
export class CarouselItemComponent {
  ratingImg: string = this._images.ratingImg;

  @Input() carouseltem: any; // Carousel Data

  constructor(private _images: Images) {}
}
