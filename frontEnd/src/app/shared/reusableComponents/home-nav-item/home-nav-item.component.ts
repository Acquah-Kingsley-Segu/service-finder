import { Component, Input } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home-nav-item',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './home-nav-item.component.html',
  styleUrl: './home-nav-item.component.css',
})
export class HomeNavItemComponent {
  @Input() listIcon!: string;
  @Input() listName!: string;
  @Input() listRoute!: string;
}
