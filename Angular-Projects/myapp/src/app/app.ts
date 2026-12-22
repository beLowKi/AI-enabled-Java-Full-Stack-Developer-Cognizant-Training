import { Component, signal } from '@angular/core';
import { Navbar } from './components/navbar/navbar';
import { Header } from './components/header/header';
import { Sidebar } from './components/sidebar/sidebar';
import { MainContent } from './components/main-content/main-content';
import { Footer } from './components/footer/footer';
import { RouterLinkActive } from '@angular/router';

@Component({
    imports: [Navbar, Header, Sidebar, MainContent, Footer, RouterLinkActive, Employ],
    selector: 'app-root',
    styleUrl: './app.css',
    templateUrl: './app.html',
})
export class App {
    protected readonly title = signal('myapp');
}
