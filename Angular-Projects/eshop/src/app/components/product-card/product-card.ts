import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { IProdcut } from '../../models/product';

@Component({
  imports: [],
  selector: 'app-product-card',
  styleUrl: './product-card.css',
  templateUrl: './product-card.html',
})
export class ProductCard {
    
    product = signal<IProdcut | undefined>(undefined);
    router = inject(Router);
    
}
