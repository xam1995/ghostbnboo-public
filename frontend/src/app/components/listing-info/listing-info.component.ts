import {Component, Input} from '@angular/core';
import {Listing} from "../../../models/listing";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-listing-info',
  templateUrl: './listing-info.component.html',
  styleUrls: ['./listing-info.component.css']
})
export class ListingInfoComponent {
  @Input()
  listing: Listing = {} as Listing;

  constructor(public userService: UserService) {
  }
}
