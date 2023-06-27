import {Component, OnInit} from '@angular/core';
import {ReviewService} from "../services/review-service/review.service";
import {Review} from "../models/review";
import {Ad} from "../models/ad";
import {AdService} from "../services/ad-service/ad.service";

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'frontend';

  constructor() {

  }

  ngOnInit(): void {

  }
}


