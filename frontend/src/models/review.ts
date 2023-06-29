export interface Review {
  userId: number;
  listingId: number;
  id: number;
  comment: string;
  title: string;
  isEdited: boolean;
  rating: number;
}
