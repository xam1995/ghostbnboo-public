import {Component, OnInit} from '@angular/core';
import {Listing} from "../../../models/listing";
import {User} from "../../../models/user";
import {UserService} from "../../../services/user-service/user.service";
import {ListingService} from "../../../services/listing-service/listing.service";

@Component({
  selector: 'app-sidebar-chats',
  templateUrl: './sidebar-chats.component.html',
  styleUrls: ['./sidebar-chats.component.css']
})
export class SidebarChatsComponent implements OnInit{

  listing: Listing = {} as Listing;
  host: User = {} as User;

  constructor(
    public userService: UserService,
    private listingService: ListingService
  ) {
  }
  ngOnInit() {

    this.listingService.findById(1).subscribe(data => {
      this.listing = data;
      this.userService.findById(data.userId).subscribe(hostData => this.host = hostData);
    })
  }
}
