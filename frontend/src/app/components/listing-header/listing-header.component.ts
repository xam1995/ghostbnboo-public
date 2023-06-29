import {Component, Input, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {User} from "../../../models/user";
import {Review} from "../../../models/review";
import {UserService} from "../../../services/user-service/user.service";
import {ActivatedRoute} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";

@Component({
  selector: 'app-listing-header',
  templateUrl: './listing-header.component.html',
  styleUrls: ['./listing-header.component.css']
})
export class ListingHeaderComponent implements OnInit{
  @Input()
  listing: Listing = {} as Listing;
  @Input()
  host: User = {} as User;
  @Input()
  reviews: Review[] = [];

  averageRating: number = 0;

  constructor(public userService: UserService, private activeRoute: ActivatedRoute, private reviewService: ReviewService) {
  }

  calculateAverageRating() {
    let sum = 0;
    for (let review of this.reviews) {
      sum += review.rating;
    }
    this.averageRating = sum / this.reviews.length;
    if (this.reviews.length === 0) {
      this.averageRating = 0.0;
    }
  }

  ngOnInit(): void {
      this.reviewService.findByListingId(this.listing.id).subscribe(data => {
        this.reviews = data;
        this.calculateAverageRating();
    });
  }
}
