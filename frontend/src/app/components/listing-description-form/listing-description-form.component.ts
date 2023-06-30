import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";
import {ActivatedRoute, Router} from "@angular/router";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-listing-description-form',
  templateUrl: './listing-description-form.component.html',
  styleUrls: ['./listing-description-form.component.css']
})
export class ListingDescriptionFormComponent implements OnInit {

  listing: Listing = {} as Listing;
  urlPattern = /^http/i;

  form = new FormGroup({
    title: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    address: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    description: new FormControl('', [Validators.required, Validators.minLength(10), Validators.maxLength(1000)]),
    pictureUrl: new FormControl('', [Validators.required, Validators.pattern(this.urlPattern)]),
    price: new FormControl('', [Validators.required, Validators.minLength(1), Validators.max(100000)])
  });

  constructor(
    private listingService: ListingService,
    private userService: UserService,
    private router: Router,
    private activatedRoute: ActivatedRoute
  ) {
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
    return this.form.get('pictureUrl')
  }

  get price() {
    return this.form.get('price')
  }

  onSubmit() {
    this.setListing();
    console.log(this.listing);
    if (this.listing.id !== undefined) {
      this.listingService.update(this.listing).subscribe(data => this.router.navigate(['/listing/' + data.id]));
    } else if (!this.form.invalid) {
      this.listingService.save(this.listing).subscribe(data => this.router.navigate(['/listing/' + data.id]));
    }
  }

  private setListing() {
    let newTitle = <string>this.title?.value;
    let newAddress = <string>this.address?.value;
    let newDescription = <string>this.description?.value;
    // @ts-ignore
    let newImage = <string>this.image?.value;
    // @ts-ignore
    let newPrice = <number>this.price?.value;

    if (this.listing.id === undefined) {
      this.listing.userId = this.userService.currentUser.id;
    }


    // @ts-ignore
    if (!this.title.pristine && !this.title.invalid) {
      this.listing.title = newTitle;
    }
    // @ts-ignore
    if (!this.address.pristine && !this.address.invalid) {
      this.listing.address = newAddress;
    }
    // @ts-ignore
    if (!this.description.pristine && !this.description.invalid) {
      this.listing.description = newDescription;
    }
    // @ts-ignore
    if (!this.image.pristine && !this.image.invalid) {
      this.listing.image = newImage;
    }
    // @ts-ignore
    if (!this.price.pristine && !this.price.invalid) {
      this.listing.price = newPrice;
    }

  }

  ngOnInit(): void {
    this.activatedRoute.params.subscribe(p => {
      this.listingService.findById(p['id']).subscribe(data => this.listing = data);
    });
  }
}
