import {Component, OnInit} from '@angular/core';
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";
import {ActivatedRoute} from "@angular/router";
import {ReviewService} from "../../../services/review-service/review.service";

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements  OnInit{
  user : User = {} as User;

  constructor(private userService : UserService, private reviewService: ReviewService, private activeRoute: ActivatedRoute) {
  }

  ngOnInit(): void {
    this.activeRoute.params.subscribe(p => {
      this.userService.findById(p["id"]).subscribe(data => this.user = data);
    });
  }


}
