import {Component, Input} from '@angular/core';
import {Review} from "../../../models/review";

@Component({
  selector: 'app-review-display',
  templateUrl: './review-display.component.html',
  styleUrls: ['./review-display.component.css']
})
export class ReviewDisplayComponent {
  @Input()
  review: Review = {} as Review

}
