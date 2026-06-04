export type UserRole = 'client' | 'artist' | 'admin';

export interface Artist {
  id: string;
  name: string;
  genre: string;
  day: 'Friday' | 'Saturday' | 'Sunday';
  time: string;
  stage: 'Stage 1' | 'Stage 2';
  image: string;
  bio: string;
  popularTrack: string;
}

export type TicketClass = 'GA-1DAY' | 'GA-3DAY' | 'VIP-3DAY';

export interface TicketType {
  id: TicketClass;
  name: string;
  price: number;
  description: string;
  perks: string[];
  remaining: number;
}

export interface PurchaseDetails {
  id: string; // Order number
  attendeeName: string;
  attendeeEmail: string;
  phone?: string;
  birthDate?: string;
  address?: string;
  ticketTypeId: TicketClass;
  ticketDay?: string; // For single day pass
  quantity: number;
  merchItems?: CartItem[];
  purchaseDate: string;
  totalPrice: number;
  status: 'confirmed' | 'cancelled';
}

export interface MerchItem {
  id: string;
  name: string;
  price: number;
  image: string;
  inStock: boolean;
  description: string;
}

export interface CartItem {
  cartItemId: string;
  type: 'ticket' | 'merch';
  itemId: string;
  name: string;
  price: number;
  quantity: number;
  day?: string; // For single day tickets
  size?: string; // For merch
}

export interface UserProfile {
  name: string;
  email: string;
  phone: string;
  birthDate: string;
  address?: string;
  isNewAccount: boolean;
}

export interface OrderDetails {
  id: string;
  user: UserProfile;
  items: CartItem[];
  totalPrice: number;
  purchaseDate: string;
  status: 'confirmed';
}
