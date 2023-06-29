import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {Listing} from "../../../models/listing";
import {ListingService} from "../../../services/listing-service/listing.service";
import {ActivatedRoute, Router} from "@angular/router";
import {UserService} from "../../../services/user-service/user.service";
import {ListingDTO} from "../../../models/listingDTO";

@Component({
  selector: 'app-listing-description-form',
  templateUrl: './listing-description-form.component.html',
  styleUrls: ['./listing-description-form.component.css']
})
export class ListingDescriptionFormComponent implements OnInit {

  listing: Listing = {} as Listing;
  private listingDTO: ListingDTO = {} as ListingDTO;

  header: string = '';

  form = new FormGroup({
    title: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    address: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    description: new FormControl('', [Validators.required, Validators.minLength(10), Validators.maxLength(1000)]),
    pictureUrl: new FormControl('', Validators.required),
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
    if (!this.form.invalid || this.form.errors === null) {
      this.setListing();
      if (this.listing.id === undefined) {
        this.listingService.save(this.listingDTO).subscribe(data => this.router.navigate(['/listing/' + data.id]));
      } else {
        console.log(this.listing)
        this.listingService.update(this.listing).subscribe(data => {
          this.router.navigate(['/listing/' + this.listing.id]);
        });
      }
    }
  }

  private setListing() {
    this.listingDTO.title = <string>this.title?.value;
    this.listingDTO.address = <string>this.address?.value;
    this.listingDTO.description = <string>this.description?.value;
    // @ts-ignore
    this.listingDTO.image = <string>this.image?.value;
    // @ts-ignore
    this.listingDTO.price = <number>this.price?.value;
    this.listingDTO.userId = this.userService.currentUser.id;


    if (this.title?.touched && !this.title.invalid) {
      this.listing.title = this.listingDTO.title;
    }

    if (this.address?.touched && !this.address.invalid) {
      this.listing.address = this.listingDTO.address;
    }

    if (this.description?.touched && !this.description.invalid) {
      this.listing.description = this.listingDTO.description;
    }

    if (this.image?.touched && !this.image.invalid) {
      this.listing.image = this.listingDTO.image;
    }

    if (this.price?.touched && !this.price.invalid) {
      this.listing.price = this.listingDTO.price;
    }

  }

  ngOnInit(): void {
    this.activatedRoute.params.subscribe(p => {
      if (p['id'] !== undefined) {
        this.listingService.findById(p['id']).subscribe(data => this.listing = data);
      }
    });
  }
}
