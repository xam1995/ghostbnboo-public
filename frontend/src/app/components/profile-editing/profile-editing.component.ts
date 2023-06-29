import {Component, OnInit} from '@angular/core';
import {User} from "../../../models/user";
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {UserService} from "../../../services/user-service/user.service";
import {ActivatedRoute, Router} from "@angular/router";

@Component({
  selector: 'app-profile-editing',
  templateUrl: './profile-editing.component.html',
  styleUrls: ['./profile-editing.component.css']
})
export class ProfileEditingComponent implements OnInit {

  user: User = {} as User;
  urlPattern = '(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?';
  pwPattern = '^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$';
  oldPW = '';

  form = new FormGroup({
    firstname: new FormControl('', [Validators.minLength(3), Validators.maxLength(100)]),
    lastname: new FormControl('', [Validators.minLength(3), Validators.maxLength(100)]),
    profiletext: new FormControl('', Validators.maxLength(3000)),
    pictureurl: new FormControl('', Validators.pattern(this.urlPattern)),
    password1: new FormControl('', [Validators.minLength(5), Validators.maxLength(20), Validators.pattern(this.oldPW)]),
    password2: new FormControl('', [Validators.minLength(5), Validators.maxLength(20), Validators.pattern(this.pwPattern)])
  })

  constructor(private userService: UserService, private router: Router, private activeRoute: ActivatedRoute) {
  }

  ngOnInit() {
    let userId = 0;
    this.activeRoute.params.subscribe(data => userId = data["id"]);
    this.userService.findById(userId).subscribe(data => {
      this.oldPW = data.password;
      this.form.controls['password1'].setValidators([Validators.minLength(5), Validators.maxLength(20), Validators.pattern(this.oldPW)]);
      this.form.controls['password1'].updateValueAndValidity();

    });
    this.userService.findById(userId).subscribe(data => this.user = data);
  }


  onSubmit() {
    if (!this.form.invalid) {
      this.updateUserprofile();
      this.userService.update(this.user).subscribe(data => console.log(data));
      let userId = 0;
      this.activeRoute.params.subscribe(data => userId = data["id"]);
      this.router.navigate(['/profile', userId]);
    }
  }

  private updateUserprofile() {
    const newFirstName: string = <string>this.firstname?.value;
    const newLastName: string = <string>this.lastname?.value;
    const newPassword: string = <string>this.password2?.value;
    const newProfileText: string = <string>this.profiletext?.value;
    const newPicture: string = <string>this.pictureurl?.value;


    this.activeRoute.params.subscribe(data => this.user.id = data["id"]);


    if (this.firstname?.touched && !this.firstname.invalid) {
      this.user.firstName = newFirstName
    }

    if (this.lastname?.touched && !this.lastname.invalid) {
      this.user.lastName = newLastName
    }

    if (this.profiletext?.touched && !this.profiletext.invalid) {
      this.user.profileText = newProfileText
    }

    if (this.pictureurl?.touched && !this.pictureurl.invalid) {
      this.user.picture = newPicture
    }

    if (this.password2?.touched && !this.password2.invalid) {
      this.user.password = newPassword
    }


  }


  get firstname() {
    return this.form.get('firstname');
  }

  get lastname() {
    return this.form.get('lastname');
  }

  get profiletext() {
    return this.form.get('profiletext');
  }

  get pictureurl() {
    return this.form.get('pictureurl');
  }

  get password1() {
    return this.form.get('password1');
  }

  get password2() {
    return this.form.get('password2');
  }

}
