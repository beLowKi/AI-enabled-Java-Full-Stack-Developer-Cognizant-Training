import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export const API_URL: string = 'https://jsonplaceholder.typicode.com/posts';

@Service()
export class Data {

    private http = inject(HttpClient);
    
    getPosts(): Observable<any> {
        return this.http.get(API_URL);
    }
    
}
