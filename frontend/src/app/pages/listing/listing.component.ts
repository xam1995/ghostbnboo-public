import {Component, Input, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";
import {ActivatedRoute} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";
import {Review} from "../../../models/review";

@Component({
  selector: 'app-listing',
  templateUrl: './listing.component.html',
  styleUrls: ['./listing.component.css']
})
export class ListingComponent implements OnInit {


  listing: Listing = {} as Listing;
  reviews: Review[] = [];

  constructor(private listingService: ListingService, private reviewService: ReviewService, private activeRoute: ActivatedRoute) {
  }

  ngOnInit(): void {
    this.activeRoute.params.subscribe(p => this.listingService.findById(p['id']).subscribe(data => this.listing = data))
    this.reviewService.findAll().subscribe(data => this.reviews = data)
  }

}
