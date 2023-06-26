import {Component, OnInit} from '@angular/core';
import {ReviewFormComponent} from "../../components/review-form/review-form.component";
import {ReviewService} from "../../../services/review-service/review.service";
import {Review} from "../../../models/review";

@Component({
  selector: 'app-review',
  templateUrl: './review.component.html',
  styleUrls: ['./review.component.css']
})
export class ReviewComponent implements OnInit{
  reviews : Review[] = [];
  constructor(private reviewService: ReviewService) {
  }
  ngOnInit(): void {
    this.reviewService.findAll().subscribe(data => this.reviews =data);
  }

}
