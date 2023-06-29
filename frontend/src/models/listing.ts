import {User} from "./user";

export interface Listing {
  id: number;
  address: string;
  title: string;
  description: string;
  image: string;
  userId: number;
  price: number;
}
