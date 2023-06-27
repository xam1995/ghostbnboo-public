import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SpookyAiComponent } from './spooky-ai.component';

describe('SpookyAiComponent', () => {
  let component: SpookyAiComponent;
  let fixture: ComponentFixture<SpookyAiComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [SpookyAiComponent]
    });
    fixture = TestBed.createComponent(SpookyAiComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
