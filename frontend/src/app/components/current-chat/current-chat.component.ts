import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {Message} from "../../../models/message";
import {MessageService} from "../../../services/message-service/message.service";
import {UserService} from "../../../services/user-service/user.service";
import {User} from "../../../models/user";

@Component({
  selector: 'app-current-chat',
  templateUrl: './current-chat.component.html',
  styleUrls: ['./current-chat.component.css']
})
export class CurrentChatComponent implements OnInit {

  messageOne: Message = {} as Message;
  receiver : User = {} as User;

  ngOnInit(): void {
    this.messageOne.listingId = 1;
    this.messageOne.receiverId = 2;
    this.userService.findById(this.messageOne.receiverId).subscribe(data => this.receiver = data);
    this.messageService.findbyListingId(this.messageOne.listingId).subscribe(data2 => {
      this.chat = data2;
    });
  }

  sendMessage() {
    this.form.reset();
  }

  chat: Message[] = [];


  form = new FormGroup({
    message: new FormControl('', [Validators.maxLength(1000)]),
  });

  constructor(public messageService: MessageService, public userService: UserService) {
  }

  get message() {
    return this.form.get('message');
  }


  onSubmit() {
    if (!this.form.invalid) {
      this.setMessage();
      this.sendMessage();
      this.userService.findById(this.messageOne.receiverId).subscribe(data => this.receiver = data);
      this.messageService.save(this.messageOne).subscribe(data => {
        this.messageService.findbyListingId(this.messageOne.listingId).subscribe(data2 => {
          this.chat = data2;
          console.log(data2);
          console.log(data);
        });
      });

    }
  }

  private setMessage() {
    this.messageOne.messageText = <string>this.message?.value;
    this.messageOne.listingId = 1;
    // TODO: make listingids dynamic
    this.messageOne.senderId = this.userService.currentUser.id;
    this.messageOne.receiverId = 2;
    this.messageOne.timestamp = Date.now();
  }


}
