import {Component, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit{
  listings: Listing[] = [];

  constructor(private listingService: ListingService) {
  }

  ngOnInit(): void {
    this.listingService.findAll().subscribe(data => this.listings = data);
  }


}
