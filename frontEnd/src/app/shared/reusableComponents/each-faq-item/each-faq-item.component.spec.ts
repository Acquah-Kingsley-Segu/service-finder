import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EachFaqItemComponent } from './each-faq-item.component';

describe('EachFaqItemComponent', () => {
  let component: EachFaqItemComponent;
  let fixture: ComponentFixture<EachFaqItemComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EachFaqItemComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(EachFaqItemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
