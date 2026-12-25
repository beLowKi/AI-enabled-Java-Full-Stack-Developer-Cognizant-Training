import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { ProductDetail } from '../../components/product-detail/product-detail';
import { Header } from '../../components/header/header';

@Component({
  imports: [Navbar, ProductDetail, Header],
  selector: 'app-product-detail-page',
  styleUrl: './product-detail-page.css',
  templateUrl: './product-detail-page.html',
})
export class ProductDetailPage {}
