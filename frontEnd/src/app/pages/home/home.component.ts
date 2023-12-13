import { Component } from '@angular/core';
import { NavbarComponent } from '../../shared/reusableComponents/navbar/navbar.component';
<<<<<<< HEAD
=======
import { ReactiveFormsModule, FormBuilder, FormGroup } from '@angular/forms';
>>>>>>> main

@Component({
  selector: 'app-home',
  standalone: true,
<<<<<<< HEAD
  imports: [NavbarComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {

=======
  imports: [NavbarComponent, ReactiveFormsModule],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css',
})
export class HomeComponent {
  // Images used on the Home Page
  mainLogo: String =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/logo.png';
  heroingImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/heroImg.png';
  shapeImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/shape.png';
  ratingImg: string =
    'https://plagiarism-media.s3.eu-west-1.amazonaws.com/rating.png';

  // Getting form values
  heroSearch!: FormGroup;
  constructor(private fb: FormBuilder) {
    this.heroSearch = this.fb.group({
      search: '',
    });
  }

  // Search Function
  onSearch() {
    if (this.heroSearch.valid) {
      // put login here
      // this.heroSearch.reset();
    }
  }
>>>>>>> main
}
