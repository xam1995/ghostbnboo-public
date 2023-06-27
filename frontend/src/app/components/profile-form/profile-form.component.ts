import {Component, Input, OnInit} from '@angular/core';
import {User} from "../../../models/user";
import {ReviewService} from "../../../services/review-service/review.service";
import {Review} from "../../../models/review";

@Component({
  selector: 'app-profile-form',
  templateUrl: './profile-form.component.html',
  styleUrls: ['./profile-form.component.css']
})
export class ProfileFormComponent implements OnInit{
  @Input()
  user: User = {} as User;

  reviews: Review[] = [];

  constructor(private reviewService: ReviewService) {
  }

  ngOnInit(): void {
    this.reviewService.findAll().subscribe(data => this.reviews = data);
  }


}
