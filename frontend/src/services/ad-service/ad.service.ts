import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Ad} from "../../models/ad";

@Injectable({
  providedIn: 'root'
})
export class AdService {

  constructor(public http: HttpClient) {
  }

  findAll(id: number) {
    return this.http.get<Ad[]>('/api/ads/l/' + id);
  }

  findById(id: number) {
    return this.http.get<Ad>('/api/ads/' + id);
  }

  save(ad: Ad) {
    return this.http.post<Ad>('/api/ads', ad);
  }

  delete(id: number) {
    return this.http.delete<Ad>('/api/ads/' + id);
  }
}
