import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { CommonModule } from '@angular/common';
import { Header } from '../../components/header/header';
import { ProductList } from '../../components/product-list/product-list';
import { RouterLink } from '@angular/router';

@Component({
  imports: [CommonModule, Navbar, Header, ProductList, RouterLink],
  selector: 'app-product-page',
  styleUrl: './product-page.css',
  templateUrl: './product-page.html',
})
export class ProductPage {
  
}
