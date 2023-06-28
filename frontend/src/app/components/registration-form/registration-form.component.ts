import {Component} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {UserService} from "../../../services/user-service/user.service";
import {Router} from "@angular/router";
import {Registration} from "../../../models/registration";

@Component({
  selector: 'app-registration-form',
  templateUrl: './registration-form.component.html',
  styleUrls: ['./registration-form.component.css']
})
export class RegistrationFormComponent {

  user: Registration = {} as Registration;

  form = new FormGroup({
    firstname: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    lastname: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(50)]),
    email: new FormControl('', [Validators.required, Validators.email]),
    superghost: new FormControl(false, Validators.required),
    password1: new FormControl('', [Validators.required, Validators.minLength(8)]),
    password2: new FormControl('', [Validators.required, Validators.minLength(8)])
  });

  constructor(private userService: UserService, private router: Router) {
  }

  get firstname() {
    return this.form.get('firstname');
  }

  get lastname() {
    return this.form.get('lastname');
  }

  get email() {
    return this.form.get('email');
  }

  get superghost() {
    return this.form.get('superghost');
  }

  get password1() {
    return this.form.get('password1');
  }

  get password2() {
    return this.form.get('password2');
  }

  onSubmit() {
    if (!this.form.invalid) {
      this.setUser();
      this.userService.save(this.user).subscribe(data => console.log(data));
      this.router.navigate(['/signupsuccess']);
    }
  }

  private setUser() {
    this.user.firstName = <string>this.firstname?.value;
    this.user.lastName = <string>this.lastname?.value;
    this.user.mail = <string>this.email?.value;
    this.user.password = <string>this.password1?.value;
    this.user.host = <boolean>this.superghost?.value;
    this.user.picture = 'https://media.istockphoto.com/id/1340782350/photo/floating-ghost-evil-spirit-looking-over-her-shoulder-in-a-derelict-asylum-hospital.jpg?s=612x612&w=0&k=20&c=tTRckdCFHaRf9tYCo1XIgW0dxdxLXf1ns3aFqrDISKU=';
    this.user.profileText = 'Hey, I just started using GhostBnBoo!';
  }

  updateButton() {
    // @ts-ignore
    if (document.getElementById('superghostlabel').innerText == "Mortal") {
      // @ts-ignore
      document.getElementById('superghostlabel').innerText = "Superghost";
    } else {
      // @ts-ignore
      document.getElementById('superghostlabel').innerText = "Mortal";
    }
  }
}
