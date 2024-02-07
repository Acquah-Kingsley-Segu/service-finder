import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HomeNavItemComponent } from './home-nav-item.component';

describe('HomeNavItemComponent', () => {
  let component: HomeNavItemComponent;
  let fixture: ComponentFixture<HomeNavItemComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [HomeNavItemComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(HomeNavItemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
