import { CommonModule } from '@angular/common';
import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { IProdcut } from '../../models/product';
import { Data } from '../../services/data';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-product-list',
  styleUrl: './product-list.css',
  templateUrl: './product-list.html',
})
export class ProductList {

    products = signal<IProdcut[]>([]);

  constructor(private data: Data) {
    this.data.getProducts().subscribe((res: any) => this.products.set(res));
  }

}
