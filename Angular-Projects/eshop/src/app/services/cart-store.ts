import { Service, signal, computed } from '@angular/core';
import { ICartItem } from '../models/cart-item';
import { IProdcut } from '../models/product';

@Service()
export class CartStore {
  items = signal<ICartItem[]>([]);
  count = computed(() => this.items().reduce((total, item) => item.quantity + total, 0));
  total = computed(() =>
    this.items().reduce((total, item) => total + item.product.price * item.quantity, 0),
  );

  addToCart(product: IProdcut) {
    this.items.update((items) => {
      const existing = items.find((item) => item.product.id === product.id);
      if (existing) {
        return items.map((item) =>
          item.product.id === product.id ? { ...item, quantity: item.quantity + 1 } : item,
        );
      }

      return [...items, { product, quantity: 1 }];
    });
  }

  removeFromCart(productId: number) {
    this.items.update((items) => items.filter((item) => item.product.id !== productId));
  }
}
