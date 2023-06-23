export interface Review {
  user_id: number;
  listing_id: number;
  id: number;
  comment: string;
  title: string;
  isEdited: boolean;
  rating: number;
}
