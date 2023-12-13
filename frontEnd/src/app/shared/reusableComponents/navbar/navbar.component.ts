import { Component } from '@angular/core';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent {

  navList:boolean = true;
  close:boolean = true;

  openNav(){
    this.close =! this.close;
  }

}
