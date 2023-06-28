import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LoginSuccessMessageComponent } from './login-success-message.component';

describe('LoginSuccessMessageComponent', () => {
  let component: LoginSuccessMessageComponent;
  let fixture: ComponentFixture<LoginSuccessMessageComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [LoginSuccessMessageComponent]
    });
    fixture = TestBed.createComponent(LoginSuccessMessageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
