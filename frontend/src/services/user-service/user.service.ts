import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {User} from "../../models/user";
import {Registration} from "../../models/registration";
import {Session} from "../../models/session";
import {Observable} from "rxjs";

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private user: User = {} as User;

  constructor(public http: HttpClient) {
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
    sessionObservable.subscribe(data => this.user = data.user);
    return sessionObservable;
  }

  logout() {
    let sessionId = sessionStorage.getItem('sessionId');

    sessionStorage.removeItem('expiresAt');
    sessionStorage.removeItem('sessionId');

    return this.http.post<User>('api/users/logout', sessionId);
  }

  isLoggedIn() {
    let tokenExpiresAt = sessionStorage.getItem('expiresAt');

    let date = new Date(<string>tokenExpiresAt);
    let today = new Date(Date.now());

    console.log(tokenExpiresAt);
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
