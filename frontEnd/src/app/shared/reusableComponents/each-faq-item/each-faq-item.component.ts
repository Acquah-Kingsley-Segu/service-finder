import { Component, Input } from '@angular/core';
import { Images } from '../../../core/models/classes/images';

@Component({
  selector: 'app-each-faq-item',
  standalone: true,
  imports: [],
  templateUrl: './each-faq-item.component.html',
  styleUrl: './each-faq-item.component.css',
})
export class EachFaqItemComponent {
  constructor(private _image: Images) {}
  // faq Images
  open = this._image.faqOpen;
  close = this._image.faqClose;

  @Input() faqItem: any; // Input property to receive FAQ data from the parent component

  isFaqOpen = true;
  isOpen = true;
  isClose = true;

  toggleFaq(): void {
    this.isClose = !this.isClose;
    this.isOpen = !this.isOpen;
    this.isFaqOpen = !this.isFaqOpen;
  }
}
