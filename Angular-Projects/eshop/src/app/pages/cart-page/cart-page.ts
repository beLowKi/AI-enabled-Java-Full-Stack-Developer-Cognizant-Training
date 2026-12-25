import { Component, inject } from '@angular/core';
import { CartStore } from '../../services/cart-store';
import { Navbar } from '../../components/navbar/navbar';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Header } from '../../components/header/header';

@Component({
  imports: [CommonModule, Navbar, RouterLink, Header],
  selector: 'app-cart-page',
  styleUrl: './cart-page.css',
  templateUrl: './cart-page.html',
})
export class CartPage {
    cart = inject(CartStore);
}
