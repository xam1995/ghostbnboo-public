import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SignupSuccessMessageComponent } from './signup-success-message.component';

describe('SignupSuccessMessageComponent', () => {
  let component: SignupSuccessMessageComponent;
  let fixture: ComponentFixture<SignupSuccessMessageComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [SignupSuccessMessageComponent]
    });
    fixture = TestBed.createComponent(SignupSuccessMessageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
