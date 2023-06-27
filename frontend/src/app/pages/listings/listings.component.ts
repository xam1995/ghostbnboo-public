import {Component, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";

@Component({
  selector: 'app-listings',
  templateUrl: './listings.component.html',
  styleUrls: ['./listings.component.css']
})
export class ListingsComponent implements OnInit {
  listings: Listing[] = [];

  constructor(private listingService: ListingService) {
  }

  ngOnInit(): void {
    this.listingService.findAll().subscribe(data => this.listings = data);
  }
}
