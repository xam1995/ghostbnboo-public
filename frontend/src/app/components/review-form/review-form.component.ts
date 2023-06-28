import { Component } from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {Router} from "@angular/router";
import {Review} from "../../../models/review";
import {ReviewService} from "../../../services/review-service/review.service";

@Component({
  selector: 'app-review-form',
  templateUrl: './review-form.component.html',
  styleUrls: ['./review-form.component.css']
})
export class ReviewFormComponent {

  review: Review = {} as Review;

  form = new FormGroup({
    title: new FormControl('', [Validators.required, Validators.minLength(1), Validators.maxLength(50)]),
    comment: new FormControl('', [Validators.required, Validators.minLength(1), Validators.maxLength(500)]),
    rating: new FormControl(1, [Validators.required, Validators.min(1), Validators.max(5)])
  });

  constructor(private reviewService: ReviewService, private router: Router) {
  }

  get title() {
    return this.form.get('title');
  }

  get comment() {
    return this.form.get('comment');
  }

  get rating() {
    return this.form.get('rating');
  }

  onSubmit() {
    if (!this.form.invalid) {
      this.setReview();
      this.reviewService.save(this.review).subscribe(data => console.log(data));
      this.router.navigate(['/listings']);
    }
  }

  private setReview() {
    this.review.title = <string>this.title?.value;
    this.review.comment = <string>this.comment?.value;
    // @ts-ignore
    this.review.rating = <number>this.rating?.value;
  }


}
