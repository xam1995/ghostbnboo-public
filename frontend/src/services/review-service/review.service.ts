import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Review} from "../../models/review";

@Injectable({
  providedIn: 'root'
})
export class ReviewService {

  constructor(public http: HttpClient) {
  }

  findAll() {
    return this.http.get<Review[]>('/api/reviews');
  }

  findById(id: number) {
    return this.http.get<Review>('/api/reviews/' + id);
  }

  findByUserId(id: number) {
    return this.http.get<Review[]>('/api/reviews/u/' + id);
  }

  findByListingId(id: number) {
    return this.http.get<Review[]>('/api/reviews/l/' + id);
  }

  save(review: Review) {
    return this.http.post<Review>('/api/reviews', review);
  }

  delete(id: number){
    return this.http.delete<Review>('/api/reviews/' + id);
  }
}
