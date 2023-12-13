import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home.component';
<<<<<<< HEAD
import { SignupComponent } from './pages/auth/signup/signup.component';
import { SigninComponent } from './pages/auth/signin/signin.component';

export const routes: Routes = [
  // Home Page
  {
    path: '',
    component: HomeComponent,
  },

  // Auth Pages
  {
    path: 'signup',
    component: SignupComponent,
  },
  {
    path: 'signin',
    component: SigninComponent,
  },
=======

export const routes: Routes = [
    {
        path: '', component: HomeComponent
    }
>>>>>>> main
];
