export interface Message {
  id: number;
  listingId: number;
  senderId: number;
  receiverId: number;
  messageText: string;
  timestamp: number;
}
