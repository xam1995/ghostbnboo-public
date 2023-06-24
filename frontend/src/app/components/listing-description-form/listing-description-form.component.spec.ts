import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListingDescriptionFormComponent } from './listing-description-form.component';

describe('ListingDescriptionFormComponent', () => {
  let component: ListingDescriptionFormComponent;
  let fixture: ComponentFixture<ListingDescriptionFormComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [ListingDescriptionFormComponent]
    });
    fixture = TestBed.createComponent(ListingDescriptionFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
