import { Component } from '@angular/core';
import { Data } from '../../../core/models/classes/data';
import { EachFaqItemComponent } from '../each-faq-item/each-faq-item.component';

@Component({
  selector: 'app-faq-item',
  standalone: true,
  imports: [EachFaqItemComponent],
  templateUrl: './faq-item.component.html',
  styleUrl: './faq-item.component.css',
})
export class FaqItemComponent {
  isOpen: boolean = true;
  isClose: boolean = true;

  constructor(private _faqItem: Data) {}

  // FAQ Data
  faqData = this._faqItem.faqItem;

  // Toggle for faq
  toggleFaq() {
    this.isClose = !this.isClose;
  }

  // toggleFaq(index: number): void {
  //   if (this.isOpen === index) {
  //     this.isOpen = false; // Close the FAQ if it's already open
  //     console.log('open');
  //   } else {
  //     this.isOpen = index; // Open the clicked FAQ
  //     console.log('close');
  //   }
}
