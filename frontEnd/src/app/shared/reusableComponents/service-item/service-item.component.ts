import { Component } from '@angular/core';
import { Data } from '../../../core/models/classes/data';

@Component({
  selector: 'app-service-item',
  standalone: true,
  imports: [],
  templateUrl: './service-item.component.html',
  styleUrl: './service-item.component.css',
})
export class ServiceItemComponent {
  constructor(private _serviceItem: Data) {}

  // Getting service items from data class
  serviceItem = this._serviceItem.serviceItems;
}
