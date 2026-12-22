import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { TitlePipe } from '../../title.pipe';

@Component({
    imports: [CommonModule, TitlePipe],
    selector: 'app-employee-list',
    styleUrl: './employee-list.css',
    templateUrl: './employee-list.html',
})
export class EmployeeList {
    employees = [
        { id: 'emp101', name: 'John Doe', gender: 'male', salary: 80_000 },
        { id: 'emp202', name: 'Sam Samson', gender: 'female', salary: 85_000 },
        { id: 'emp003', name: 'Bob Bill', gender: 'male', salary: 90_000 },
    ];

    // refreshData() {
    //     this.employees.push({
    //         id: 'emp322',
    //         name: 'Jake Carl',
    //         gender: 'male',
    //         salary: 100_000
    //     });
    // }
    
    trackById(employee: any) {
        return employee.id;
    }
}
