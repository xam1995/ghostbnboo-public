import {Component, Input} from '@angular/core';
import {Listing} from "../../../models/listing";

@Component({
  selector: 'app-listing-header',
  templateUrl: './listing-header.component.html',
  styleUrls: ['./listing-header.component.css']
})
export class ListingHeaderComponent {
  @Input()
  listing: Listing = {} as Listing;
}
