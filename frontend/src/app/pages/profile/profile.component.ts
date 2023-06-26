import {Component, OnInit} from '@angular/core';
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements  OnInit{
  users : User[] = [];
  user?: User;

  constructor(private userService : UserService) {
  }

  ngOnInit(): void {
    this.userService.findAll().subscribe(data => this.users = data);
    this.userService.findById(1).subscribe(data => this.user = data);
  }


}
