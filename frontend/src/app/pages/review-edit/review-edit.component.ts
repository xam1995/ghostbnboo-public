import {Component, OnInit} from '@angular/core';
import {ListingService} from "../../../services/listing-service/listing.service";
import {Listing} from "../../../models/listing";
import {ActivatedRoute} from "@angular/router";

@Component({
  selector: 'app-review-edit',
  templateUrl: './review-edit.component.html',
  styleUrls: ['./review-edit.component.css']
})
export class ReviewEditComponent implements OnInit{

  listing: Listing = {} as Listing;

  constructor(private listingService: ListingService, private route: ActivatedRoute) {
  }

  ngOnInit(): void {
    this.route.params.subscribe(p =>  this.listingService.findById(p['id']).subscribe(data => this.listing = data));

  }
}
