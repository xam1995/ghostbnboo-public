import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SpookyHouseComponent } from './spooky-house.component';

describe('SpookyHouseComponent', () => {
  let component: SpookyHouseComponent;
  let fixture: ComponentFixture<SpookyHouseComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [SpookyHouseComponent]
    });
    fixture = TestBed.createComponent(SpookyHouseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
