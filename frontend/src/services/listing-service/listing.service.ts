import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Listing} from "../../models/listing";
import {ListingDTO} from "../../models/listingDTO";

@Injectable({
  providedIn: 'root'
})
export class ListingService {

  constructor(public http: HttpClient) { }

  findAll() {
    return this.http.get<Listing[]>("/api/listings");
  }
  findById(id: number) {
    return this.http.get<Listing>("/api/listings/"+ id);
  }

  save(listing : ListingDTO) {
    return this.http.post<Listing>("/api/listings", listing);
  }

  update(listing : Listing) {
    return this.http.put<Listing>("/api/listings/" + listing.id, listing);
  }


  delete(id: number) {
    return this.http.delete<Listing>("/api/listings/" + id);
  }


}
