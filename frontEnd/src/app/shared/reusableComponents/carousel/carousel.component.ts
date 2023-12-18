import { Component, OnInit } from '@angular/core';
import { CarouselItemComponent } from '../carousel-item/carousel-item.component';
import { Data } from '../../../core/models/classes/data';
import { Images } from '../../../core/models/classes/images';

@Component({
  selector: 'app-carousel',
  standalone: true,
  imports: [CarouselItemComponent],
  templateUrl: './carousel.component.html',
  styleUrl: './carousel.component.css',
})
export class CarouselComponent implements OnInit {
  constructor(private _carouseldata: Data, private _image: Images) {}
  // Images
  leftArrow = this._image.leftArrow;
  rightArrow = this._image.rightArrow;

  carouselData = this._carouseldata.carouselData;

  currentIndex = 0;
  itemWidth = 100; // Adjust the width of each carousel item as needed
  translateValue = 0;

  // Carousel function
  ngOnInit(): void {
    this.updateTranslateValue();
  }

  next() {
    this.currentIndex = (this.currentIndex + 1) % this.carouselData.length;
    this.updateTranslateValue();
  }

  prev() {
    this.currentIndex =
      (this.currentIndex - 1 + this.carouselData.length) %
      this.carouselData.length;
    this.updateTranslateValue();
  }

  updateTranslateValue() {
    this.translateValue = -this.currentIndex * this.itemWidth;
  }
}
