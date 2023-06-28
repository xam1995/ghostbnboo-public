import {User} from "./user";

export interface Session {

  id: string;
  user: User;
  expiresAt: Date;
}
