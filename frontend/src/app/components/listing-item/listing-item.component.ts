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
export class ListingItemComponent implements OnInit {
  @Input()
  listing: Listing = {} as Listing;

  reviews: Review[] = [];

  constructor(
    private activeRoute: ActivatedRoute,
    private reviewService: ReviewService
  ) {
  }

  ngOnInit(): void {
    if (this.listing.id !== undefined) {
      this.reviewService.findByListingId(this.listing.id).subscribe(data => {
        this.reviews = data;
      });
    }
  }


}
