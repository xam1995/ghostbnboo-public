import {Component, Input, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {ActivatedRoute} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";
import {Review} from "../../../models/review";

@Component({
  selector: 'app-listing-item',
  templateUrl: './listing-item.component.html',
  styleUrls: ['./listing-item.component.css']
})
export class ListingItemComponent implements OnInit{
  @Input()
  listing: Listing = {} as Listing;

  reviews: Review[] = [];

  averageRating: number = 0;

  constructor(
    private activeRoute: ActivatedRoute,
    private reviewService: ReviewService
  ) {}

  calculateAverageRating() {
    let sum = 0;
    for (let review of this.reviews) {
      sum += review.rating;
    }
    this.averageRating = sum / this.reviews.length;
    if (this.reviews.length < 1) {
      this.averageRating = 0.0;
    }
  }

  ngOnInit(): void {
    this.activeRoute.params.subscribe(p => this.reviewService.findByListingId(p['id']).subscribe(data => {
      this.reviews = data;
      this.calculateAverageRating();
    }));
  }


}
