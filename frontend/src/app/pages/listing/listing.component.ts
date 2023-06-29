import {Component} from '@angular/core';
import {Listing} from "../../../models/listing";
import {Review} from "../../../models/review";
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-listing',
  templateUrl: './listing.component.html',
  styleUrls: ['./listing.component.css']
})
export class ListingComponent {


  listing: Listing = {} as Listing;
  reviews: Review[] = [];
  host: User = {} as User;
  averageRating: number = 0;

  constructor(
    public userService: UserService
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

}
