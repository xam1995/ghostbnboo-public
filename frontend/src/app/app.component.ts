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
  reviews: Review[] = [];
  testReview: Review = {} as Review;
  postReview: Review = {} as Review;
  testAd: Ad = {} as Ad;
  postAd: Ad = {} as Ad;

  ads: Ad[] = [];

  constructor(private reviewService: ReviewService, private adService: AdService) {

  }

  ngOnInit(): void {
    this.reviewService.findAll().subscribe(data => this.reviews = data);

    this.reviewService.findById(1).subscribe(data => this.testReview = data);

    this.postReview.title = 'Hellur';
    this.reviewService.save(this.postReview).subscribe(data => this.postReview = data);

    this.adService.findAll(1).subscribe(data => this.ads = data);
    this.adService.findById(45).subscribe(data => this.testAd = data);

    this.postAd.title = "123456dfsf"
    this.adService.save(this.postAd);
  }
}


