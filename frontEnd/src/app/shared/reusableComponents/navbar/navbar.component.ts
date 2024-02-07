import { Component, Input } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Images } from '../../../core/models/classes/images';
import { HomeNavItemComponent } from '../home-nav-item/home-nav-item.component';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css',
  imports: [RouterLink, HomeNavItemComponent],
})
export class NavbarComponent {
  constructor(private _images: Images, private _authService: AuthService) {}
  @Input() isLogedIn!: boolean;

  // menu Icon
  menuIcon: string = this._images.menuBurger;
  mainLogo: String = this._images.mainLogo;
  notificationPurple: string = this._images.notificationPurple;
  menuPurple: string = this._images.menuPurle;
  profileImg: string = this._images.profileImg;
  dashboard: string = this._images.dashboard2;
  servicePage: string = this._images.servicePage;
  logoutIcon: string = this._images.logout;

  navList: boolean = true;
  close: boolean = true;
  showhomeList: boolean = true;
  // Toggle function
  openNav() {
    this.close = !this.close;
  }

  // Logout function
  logout() {
    this._authService.logOut();
  }

  homeMenuOpen() {
    this.showhomeList = !this.showhomeList;
  }
}
