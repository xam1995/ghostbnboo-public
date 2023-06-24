import {Component, Input} from '@angular/core';
import {Listing} from "../../../models/listing";

@Component({
  selector: 'app-listing-item',
  templateUrl: './listing-item.component.html',
  styleUrls: ['./listing-item.component.css']
})
export class ListingItemComponent {
  @Input()
  listing: Listing = {} as Listing;
}
