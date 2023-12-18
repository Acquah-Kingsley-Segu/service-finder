import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css',
})
export class NavbarComponent {
  constructor() {}
  // menu Icon
  menuIcon: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/menu-burger.png';
  mainLogo: String =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/logo.png';

  navList: boolean = true;
  close: boolean = true;
  // Toggle function
  openNav() {
    this.close = !this.close;
  }
}
