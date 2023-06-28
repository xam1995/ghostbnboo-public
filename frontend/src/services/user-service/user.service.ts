import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {User} from "../../models/user";
import {Registration} from "../../models/registration";

@Injectable({
  providedIn: 'root'
})
export class UserService {




  constructor(public http: HttpClient) {
  }

  findAll(){
    return this.http.get<User[]>('/api/users');
  }

  findById(id: number){
    return this.http.get<User>('/api/users/' + id);
  }

  save(user: Registration){
    return this.http.post<User>('/api/users', user);
  }

  update(user: User){
    return this.http.put<User>('/api/users/' + user.id, user);
  }

  delete(id: number){
    return this.http.delete<User>('/api/users/' + id);
  }

}
