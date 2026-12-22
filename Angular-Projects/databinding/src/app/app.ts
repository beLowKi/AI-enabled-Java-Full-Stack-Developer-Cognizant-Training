import { Component, signal } from '@angular/core';
import { EmployeeList } from './components/employee-list/employee-list';
import { CommonModule } from '@angular/common';
import { Test } from './components/test/test';

@Component({
    imports: [CommonModule, EmployeeList, Test],
    selector: 'app-root',
    styleUrl: './app.css',
    templateUrl: './app.html',
})
export class App {
    protected readonly title = signal('myapp');
}
