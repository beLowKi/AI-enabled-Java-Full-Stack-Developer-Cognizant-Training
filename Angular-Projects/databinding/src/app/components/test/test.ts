import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
    imports: [CommonModule, FormsModule],
    selector: 'app-test',
    styleUrl: './test.css',
    templateUrl: './test.html',
})
export class Test {
    
    name = 'Mark Smith';

    person = {
        firstName: 'Mark',
        lastName: 'Smith'
    };

    currentDate = new Date();
    
}
