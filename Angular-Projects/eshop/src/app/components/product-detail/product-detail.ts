import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { ActivatedRoute } from '@angular/router';
import { CartStore } from '../../services/cart-store';

@Component({
  imports: [CommonModule],
  selector: 'app-product-detail',
  styleUrl: './product-detail.css',
  templateUrl: './product-detail.html',
})
export class ProductDetail {

    private route = inject(ActivatedRoute);
    private data = inject(Data);
    private cartStore = inject(CartStore);

    private id!: number;
    product = signal<any>(null);
    added = signal<boolean>(false);

    constructor() {
        this.id = Number(this.route.snapshot.paramMap.get('id'));
        this.data.getProduct(this.id).subscribe(p => this.product.set(p));
    }

    addToCart() {
        const product = this.product();
        if (product) {
            this.cartStore.addToCart(product);
            this.added.set(true);
        }
    }
}
