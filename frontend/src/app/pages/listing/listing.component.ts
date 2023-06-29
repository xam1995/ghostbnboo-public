import {Component, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";
import {ActivatedRoute} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";
import {Review} from "../../../models/review";
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-listing',
  templateUrl: './listing.component.html',
  styleUrls: ['./listing.component.css']
})
export class ListingComponent implements OnInit {


  listing: Listing = {} as Listing;
  reviews: Review[] = [];
  host: User = {} as User;
  averageRating: number = 0;

  constructor(
    private listingService: ListingService,
    private reviewService: ReviewService,
    public userService: UserService,
    private activeRoute: ActivatedRoute
  ) {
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
    this.activeRoute.params.subscribe(p => this.listingService.findById(p['id']).subscribe(data => {
      this.listing = data;
      this.reviewService.findByListingId(p['id']).subscribe(data => {
        this.reviews = data;
        this.calculateAverageRating();
      });
      this.userService.findById(this.listing.userId).subscribe(data => this.host = data);
    }))
  }

}
