export interface MenuVariant {
  id: string;
  sizeLabel: string;
  price: number;
  available: boolean;
}

export interface MenuItem {
  id: string;
  name: string;
  description: string;
  category: 'PIZZA' | 'DRINK' | 'DESSERT' | 'SIDE' | 'COMBO';
  available: boolean;
  variants: MenuVariant[];
}

export interface HomeMenuResponse {
  pizzas: MenuItem[];
  drinks: MenuItem[];
  others: MenuItem[];
}

export interface CartItem {
  variantId: string;
  itemName: string;
  sizeLabel: string;
  price: number;
  quantity: number;
}
