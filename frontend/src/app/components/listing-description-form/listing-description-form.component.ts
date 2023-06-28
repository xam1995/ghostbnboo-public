import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";
import {ActivatedRoute, Router} from "@angular/router";

@Component({
  selector: 'app-listing-description-form',
  templateUrl: './listing-description-form.component.html',
  styleUrls: ['./listing-description-form.component.css']
})
export class ListingDescriptionFormComponent implements OnInit{

  private listing: Listing = {} as Listing;

  header: string = '';

  form = new FormGroup({
    title: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    address: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    description: new FormControl('', [Validators.required, Validators.minLength(10), Validators.maxLength(1000)]),
    pictureUrl: new FormControl('', Validators.required),
    price: new FormControl('', [Validators.required, Validators.minLength(1), Validators.max(100000)])
  });

  constructor(private listingService: ListingService, private router: Router, private activatedRoute: ActivatedRoute) {
  }


  get title() {
    return this.form.get('title')
  }

  get address() {
    return this.form.get('address')
  }

  get description() {
    return this.form.get('description')
  }

  get image() {
    return this.form.get('pictureurl')
  }

  get price() {
    return this.form.get('price')
  }

  onSubmit() {
    if (!this.form.invalid) {
      this.setListing();
      this.listingService.save(this.listing).subscribe(data => console.log(data));
      this.router.navigate(['/listing']);
    }


  }

  private setListing() {
    this.listing.title = <string>this.title?.value;
    this.listing.address = <string>this.address?.value;
    this.listing.description = <string>this.description?.value;
    // @ts-ignore
    this.listing.image = <string>this.image?.value;
    // @ts-ignore
    this.listing.price = <number>this.price?.value;
  }

  ngOnInit(): void {

  }
}
