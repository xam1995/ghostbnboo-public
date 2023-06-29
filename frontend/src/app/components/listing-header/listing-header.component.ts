import {Component, Input, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {User} from "../../../models/user";
import {Review} from "../../../models/review";
import {UserService} from "../../../services/user-service/user.service";
import {ActivatedRoute, Router} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";
import {ListingService} from "../../../services/listing-service/listing.service";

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

  reviews: Review[] = [];

  averageRating: number = 0;

  constructor(
    public userService: UserService,
    private activeRoute: ActivatedRoute,
    private reviewService: ReviewService,
    private listingService: ListingService,
    private router: Router
  ) {
  }

  calculateAverageRating() {
    let sum = 0;
    for (let review of this.reviews) {
      sum += review.rating;
    }
    if (this.reviews.length === 0) {
      return 0.0;
    }
    return sum / this.reviews.length;
  }

  delete() {
    this.listingService.delete(this.listing.id).subscribe(data => {
      this.router.navigate(['/listings'])
    });
  }

  ngOnInit(): void {
    this.activeRoute.params.subscribe(p => this.listingService.findById(p['id']).subscribe(data => {
      this.listing = data;
      this.reviewService.findByListingId(p['id']).subscribe(data => {
        this.reviews = data;
        this.calculateAverageRating();
      });
    }))
  }

}
