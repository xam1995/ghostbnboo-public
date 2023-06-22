import {Component, OnInit} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Listing} from "../models/listing";

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'frontend';
  listings: Listing[] = [
    {title: "Geistervilla", id: 1, description: "bla bla", address:"Gruselstraße 3", image: "http://linkToImage", user_id:1},
  ];

  constructor(private http: HttpClient) {

  }

  ngOnInit(): void {
    this.http.get<Listing[]>('api/listings').subscribe(resultFromHttpRequest => this.listings = resultFromHttpRequest)
  }
}


