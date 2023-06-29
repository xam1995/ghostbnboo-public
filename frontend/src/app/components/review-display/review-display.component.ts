import {Component, Input, OnInit} from '@angular/core';
import {Review} from "../../../models/review";
import {UserService} from "../../../services/user-service/user.service";
import {ListingService} from "../../../services/listing-service/listing.service";
import {User} from "../../../models/user";
import {Listing} from "../../../models/listing";

@Component({
  selector: 'app-review-display',
  templateUrl: './review-display.component.html',
  styleUrls: ['./review-display.component.css']
})
export class ReviewDisplayComponent implements OnInit{
  @Input()
  review: Review = {} as Review
  reviewer: User = {} as User;
  listing: Listing = {} as Listing;

  constructor(private userService: UserService, private listingService: ListingService) {
  }

  ngOnInit(): void {
    this.userService.findById(this.review.userId).subscribe(data => this.reviewer = data);
    this.listingService.findById(this.review.listingId).subscribe(data => this.listing = data);
  }

}
