import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';

import { provideToastr } from 'ngx-toastr';
import { provideAnimations } from '@angular/platform-browser/animations';
// static datas eg. images, etc
import { Images } from './core/models/classes/images';
import { Data } from './core/models/classes/data';

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideAnimations(), // required animations providers
    provideToastr(),
    Images,
    Data,
  ],
};
