export {};

// Task 1 A basic class
class Book {
    title: string;
    author: string;

    constructor(title: string, author: string) {
        this.title = title;
        this.author = author;
    }

    getInfo(): string {
        return `${this.title} by ${this.author}`;
    }
}

const b = new Book("Ready Player One", "Ernest Cline");
console.log(b.getInfo());

// Task 2 Access modifiers and readonly
console.log();

class LibraryMember {
    readonly memberId: string;
    private borrowedCount = 0;

    constructor(memberId: string) {
        this.memberId = memberId;
    }

    borrow(b: Book): void {
        if (this.borrowedCount >= 3) {
            console.log("Limit reached: you can borrow only 3 books");
            return;
        }

        this.borrowedCount++;
    }

    getBorrowedCount(): number {
        return this.borrowedCount;
    }
}

const lb = new LibraryMember("1");
lb.borrow(b);
lb.borrow(new Book("Fahrenheit 451", "Ray Bradbury"));
lb.borrow(new Book("The Alchemyst", "Michael Scott"));
lb.borrow(new Book("Healing Politics", "Abdul El-Sayed"));

// "Error: Cannot assign to 'memberId' because it is a read-only property."
// lb.memberId = "20";

// Task 3 Parameter properties
console.log();

class Laptop {
    public brand: string;
    private price: number;

    constructor(brand: string, price: number) {
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent: number): number {
        return this.price * (1 - percent / 100.0);
    }
}

const lpt = new Laptop("Dell", 50_000);
console.log(`Dell laptop at 10% discount: ${lpt.priceAfterDiscount(10)}`);

// Task 4 Getters and setters
console.log();

class Result {

    private _score: number = 0;

    set score(value: number) {
        if ( value < 0 || value > 100 ) {
            console.log(`Invalid score: ${value}`);
            return;
        }
        
        this._score = value;
    }

    get grade() : string {
        if ( this._score >= 90 ) {
            return 'A';
        }

        if ( this._score >= 75 ) {
            return 'B';
        }

        if ( this._score >= 50 ) {
            return 'C';
        }

        return 'F';
    }
    
}

const rs = new Result();
rs.score = 120;
rs.score = 82;
console.log(`Grade: ${rs.grade}`);


// Task 5 Static members
console.log();

class IdGenerator {

    static nextId: number = 1;

    static generate() : string {
        return `EMP${IdGenerator.nextId++}`;
    }
    
}

console.log(`Generated ID: ${IdGenerator.generate()}`);
console.log(`Generated ID: ${IdGenerator.generate()}`);
console.log(`Generated ID: ${IdGenerator.generate()}`);


// Task 6 Inheritance with extends and super
console.log();

class Employee {

    name: string;
    salary: number;

    constructor(name: string, salary: number) {
        this.name = name;
        this.salary = salary;
    }
    
    describe() : string {
        return `${this.name} earns ₹${this.salary}`
    }
    
}


class Manager extends Employee {

    teamSize: number;

    constructor(name: string, salary: number, teamSize: number) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    describe(): string {
        return `${super.describe()} and manages ${this.teamSize} people`
    }
    
}

const e1 = new Employee("Malcolm", 80_000);
const m1 = new Manager("Manager1", 120_000, 3);
console.log("Employee:", e1.describe());
console.log("Manager:", m1.describe());


// Task 7 Abstract classes
console.log();

abstract class Vehicle {

    name: string;

    constructor(name: string) {
        this.name = name;
    }

    abstract wheels() : number;

    info() : string {
        return `${this.name} has ${this.wheels()} wheels`;
    }
    
}


class Car extends Vehicle {

    wheels() : number {
        return 4;
    }
    
}

class Bike extends Vehicle {

    wheels(): number {
        return 2;
    }
    
}

const vehicles : Vehicle[] = [
    new Car("Suburu"),
    new Bike("Yamaha"),

    // Error: Cannot create an instance of an abstract class.
    // new Vehicle("test")
];

vehicles.forEach(v => console.log(v.info()));


// Task 8 Implementing an interface
console.log();

interface Payable {
    pay(amount: number) : string;
}

class UpiPayment implements Payable {

    id: string;

    constructor(id: string) {
        this.id = id;
    }

    pay(amount: number) : string {
        return `Paid ₹${amount} using UPI ${this.id}`
    }

}

class CardPayment implements Payable {

    endingIn: number;

    constructor(endingIn: number) {
        this.endingIn = endingIn;
    }

    pay(amount: number): string {
        return `Paid ₹${amount} using card ending in ${this.endingIn}`;
    }
    
}

const payables : Payable[] = [
    new UpiPayment("asha@okbank"),
    new CardPayment(4321),
];

payables.forEach(p => console.log(p.pay(500)));


// Think about it response
/*

An abstract class can have abstract and defined methods whereas
an interface can only have abstract methods. Additionally,
classes can only extend 1 class but can implement multiple
interface.

*/