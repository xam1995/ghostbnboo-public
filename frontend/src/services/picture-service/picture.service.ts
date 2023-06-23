import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Picture} from "../../models/picture";


@Injectable({
  providedIn: 'root'
})
export class PictureService {

  constructor(public http: HttpClient) { }

  findAll() {
    return this.http.get<Picture[]>("/api/pictures");
  }
  findById(id: number) {
    return this.http.get<Picture>("/api/pictures/" + id);
  }

  save(picture : Picture) {
    return this.http.post<Picture>("/api/pictures", picture);
  }

  delete(id: number) {
    return this.http.delete<Picture>("/api/pictures/" + id);
  }
}
