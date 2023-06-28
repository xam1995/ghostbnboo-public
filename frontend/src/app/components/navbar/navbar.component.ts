import {Component, OnInit} from '@angular/core';
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit{

  user?: User = {} as User;

  constructor(private userService: UserService) {
  }
  ngOnInit(): void {
    let userId = sessionStorage.getItem("userId");
    if (userId !== null) {
        this.userService.findById(Number(userId)).subscribe(data => this.user = data);
    }
  }


}
