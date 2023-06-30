import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {User} from "../../models/user";
import {Registration} from "../../models/registration";
import {Session} from "../../models/session";
import {Observable} from "rxjs";
import {Router} from "@angular/router";
import {CookieService} from "ngx-cookie-service";

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private user: User = {} as User;

  constructor(
    public http: HttpClient,
    private router: Router,
    private cookieService: CookieService
  ) {
  }

  get currentUser() {
    return this.user;
  }

  findAll() {
    return this.http.get<User[]>('/api/users');
  }

  findById(id: number) {
    return this.http.get<User>('/api/users/' + id);
  }

  login(username: string, password: string) {
    let login = {
      username: username,
      password: password
    };
    let sessionObservable: Observable<Session> = this.http.post<Session>('api/users/login', login);
    sessionObservable.subscribe(data => {
      this.user = data.user;
      this.cookieService.set("sessionId", data.id);
      // @ts-ignore
      this.cookieService.set("userId", <string>data.user.id);
      // @ts-ignore
      this.cookieService.set("expiresAt", <string>data.expiresAt);
      this.router.navigate(['/loginsuccess']);
    });

    return sessionObservable;
  }

  logout() {
    let sessionId = this.cookieService.get('sessionId');

    this.cookieService.delete('userId');
    this.cookieService.delete('sessionId');
    this.cookieService.delete('expiresAt');

    return this.http.post<User>('api/users/logout', sessionId);
  }

  isLoggedIn() {
    let tokenExpiresAt = this.cookieService.get('expiresAt');

    let date = new Date(<string>tokenExpiresAt);
    let today = new Date(Date.now());

    if (this.currentUser.id === undefined && this.cookieService.get('userId') !== '') {
      this.findById(Number(this.cookieService.get('userId'))).subscribe(data => this.user = data);
    }
    return date > today;

  }

  save(user: Registration) {
    return this.http.post<User>('/api/users', user);
  }

  update(user: User) {
    return this.http.put<User>('/api/users/' + user.id, user);
  }

  delete(id: number) {
    return this.http.delete<User>('/api/users/' + id);
  }

}
