import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Message} from "../../models/message";


@Injectable({
  providedIn: 'root'
})
export class MessageService {

  constructor(public http: HttpClient) {
  }

  findAll() {
    return this.http.get<Message[]>('/api/messages');
  }

  findById(id: number) {
    return this.http.get<Message>('/api/messages' + id);
  }

  findByUserId(user_id: number) {
    return this.http.get<Message>('api/messages/u/' + user_id);
  }

  save(message: Message) {
    return this.http.post<Message>('api/messages', message);
  }

  delete(id: number) {
    return this.http.delete<Message>('api/messages/' + id);
  }

  deleteByUserId(user_id: number) {
    return this.http.delete<Message>('api/messages/u/' + user_id);
  }

  findbyListingId(listingId: number) {
    return this.http.get<Message[]>(
      'api/messages/l/' + listingId
    );
  }
}
