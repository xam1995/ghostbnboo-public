import {Component, Input, OnInit} from '@angular/core';
import {Review} from "../../../models/review";
import {UserService} from "../../../services/user-service/user.service";
import {ListingService} from "../../../services/listing-service/listing.service";
import {User} from "../../../models/user";
import {Listing} from "../../../models/listing";
import {ReviewService} from "../../../services/review-service/review.service";
import {Router} from "@angular/router";

@Component({
  selector: 'app-review-display',
  templateUrl: './review-display.component.html',
  styleUrls: ['./review-display.component.css']
})
export class ReviewDisplayComponent implements OnInit {
  @Input()
  review: Review = {} as Review
  reviewer: User = {} as User;
  listing: Listing = {} as Listing;

  constructor(
    public userService: UserService,
    private listingService: ListingService,
    private reviewService: ReviewService,
    private router: Router
  ) {
  }

  delete() {
    this.reviewService.delete(this.review.id).subscribe(data => {
      console.log(data);
      this.router.navigate(['/listing/'+ data.listingId])
    });

  }

  ngOnInit(): void {
    this.userService.findById(this.review.userId).subscribe(data => this.reviewer = data);
    this.listingService.findById(this.review.listingId).subscribe(data => this.listing = data);
  }

}
