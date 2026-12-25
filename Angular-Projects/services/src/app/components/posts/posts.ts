import { Component, inject, signal } from '@angular/core';
import { Data } from '../../services/data';
import { CommonModule } from '@angular/common';

@Component({
    imports: [CommonModule],
    selector: 'app-posts',
    styleUrl: './posts.css',
    templateUrl: './posts.html',
})
export class Posts {

    posts = signal<any[]>([]);
    private data = inject(Data);

    constructor() {
        this.data.getPosts().subscribe((res) => {
            this.posts.set(res);
        });
    }
    
}
