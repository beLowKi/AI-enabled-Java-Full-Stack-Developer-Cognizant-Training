// Employee and PermanentEmployee - Implement Inheritance
"use strict";

class Employee {

    constructor(name, id, salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    displayDetails() {
        console.log(`${this.id} | ${this.name} | ${this.salary}`);
    }
    
}

class PermanentEmployee extends Employee {

    constructor(name, id, salary, bonus) {
        super(name, id, salary);
        this.bonus = bonus;
    }

    displayDetails() {
        super.displayDetails();
        console.log(`Bonus: ${this.bonus}`);
    }
    
}

const emp = new Employee("Malcolm", 1, 80000);
const pEmp = new PermanentEmployee("Sally", 2, 100000, 2500);

console.log('Employee details:');
emp.displayDetails();

console.log('\nPermanentEmployee details');
pEmp.displayDetails();
