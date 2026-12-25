import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { IProdcut } from '../models/product';

@Service()
export class Data {
    private http = inject(HttpClient);

    getProducts(): Observable<IProdcut[]> {
        return this.http.get<IProdcut[]>('https://fakestoreapi.com/products');
    }

    getProduct(id: number): Observable<IProdcut> {
        return this.http.get<IProdcut>(`https://fakestoreapi.com/products/${id}`);
    }
}
