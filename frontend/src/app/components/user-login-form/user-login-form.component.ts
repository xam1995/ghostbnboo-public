import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {UserService} from "../../../services/user-service/user.service";
import {Router} from "@angular/router";
import {Observable} from "rxjs";
import {Session} from "../../../models/session";

@Component({
  selector: 'app-user-login-form',
  templateUrl: './user-login-form.component.html',
  styleUrls: ['./user-login-form.component.css']
})
export class UserLoginFormComponent implements OnInit {
  hauntFactor = 0.0;

  form: FormGroup = new FormGroup({
    email: new FormControl('', [Validators.required, Validators.email]),
    password: new FormControl('', [Validators.required, Validators.minLength(8)]),
  })

  constructor(private userService: UserService, private router: Router) {
  }

  get email() {
    return this.form.get('email');
  }

  get password() {
    return this.form.get('password');
  }

  onSubmit() {
    let loginOberservable: Observable<Session> = this.userService.login(this.email?.value, this.password?.value);

    loginOberservable.subscribe(data => {
      sessionStorage.setItem("sessionId", data.id);
      // @ts-ignore
      sessionStorage.setItem("expiresAt", <string>data.expiresAt);
      this.router.navigate(['/loginsuccess']);
    });

  }

  callSpookyAi() {
    this.hauntFactor = Math.random();
  }

  ghostReply = () => {
    if (document.getElementById('booQuestion') != null) {
      // @ts-ignore
      document.getElementById('booQuestion').innerHTML = "<div>Well, too bad, I don't know it either...</div>";
      // @ts-ignore
      setTimeout(() => document.getElementById('booQuestion').innerHTML = "<div>Why are you still here?</div>", 4000)
      // @ts-ignore
      setTimeout(() => document.getElementById('booQuestion').innerHTML = "<div>Now go away...", 9000)

      setTimeout(() =>
          // @ts-ignore
          document.getElementById('booQuestion').innerHTML = "<div>Okay, then I have to make you disappear ..."
        , 13000);
      setTimeout(() =>
          // @ts-ignore
          document.getElementById('booQuestion').innerHTML = "<div>Just like the ones before you ..."
        , 16000);
      setTimeout(() =>
          this.router.navigate(['/404'])
        , 19000)

    }
  }

  ngOnInit(): void {
    this.callSpookyAi();
  }
}
