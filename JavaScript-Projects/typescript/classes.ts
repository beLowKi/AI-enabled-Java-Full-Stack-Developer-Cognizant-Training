class Product {
    public id: number;
    public name: string;
    public price: number;

    constructor (id: number, name: string, price: number) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /**
     * Returns the details of the product
     */
    public display() : string {
        return `${this.id} | ${this.name} | ${this.price}`;
    }
    
}

let p1 = new Product(0, "Chips", 8.99);
console.log(p1.display());


class BankAccount {

    readonly accountNumber: string;
    private balance: number;
    protected bank: string = "USAA";

    constructor (accountNumber: string) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }
    
    deposit(amount: number) : void {
        if (amount <= 0) throw new Error("Amount must be greater than 0");
        this.balance += amount;
    }

    withdraw(amount : number) : void {
        if (amount <= 0) throw new Error("Amount must be greater than 0");
        if (amount > this.balance) throw new Error("Insufficient balance");
        this.balance -= amount;
    }

    getBalance() : number {
        return this.balance;
    }

}

let acc = new BankAccount("123");
// acc.deposit(-1);  // Throws Error
acc.deposit(100);
acc.withdraw(50);
// acc.withdraw(51); // Throws Error
console.log(acc.accountNumber, acc.getBalance());


// Static member belongs to a Class 
class Counter {

    static count: number = 0;

    static increment(): number {
        return Counter.count++;
    }
    
}

Counter.increment();
Counter.increment();
Counter.increment();
Counter.increment();

console.log("\nCounter number:", Counter.count);


// Inheritence in TS
class Person {
    name: string = "";
    age: number = 0;

    constructor(name: string, age: number) {
        this.name = name;
        this.age = age;
    }

    greet() : string {
        return "Hello " + this.name;
    }
}

class Student extends Person {

    course: string = "";

    constructor(name: string, age: number, course: string) {
        super(name, age);
        this.course = course;
    }

    greet() : string {
        return super.greet() + ". This is class " + this.course;
    }

}

let student = new Student("Malcolm", 22, "CognizantTraining");
console.log("\n" + student.greet());

// abstract class
console.log();

abstract class Shape {

    abstract area() : number;

    describe() : string {
        return "This is a shape";
    }
    
}

class Circle extends Shape {

    radius: number;

    constructor(radius: number) {
        super();
        this.radius = radius;
    }
    
    area() : number {
        return Math.PI * ( this.radius ** 2 );
    }

    describe(): string {
        return super.describe() + " of Area " + this.area();
    }
    
}

class Rectangle extends Shape {

    width: number;
    height: number;

    constructor(width: number, height: number) {
        super();
        this.width = width;
        this.height = height;
    }

    area() : number {
        return this.width * this.height;
    }
    
    describe(): string {
        return super.describe() + " of Area " + this.area();
    }
    
}

const shapes: Shape[] = [
    new Circle(5),
    new Rectangle(3, 4),
    new Rectangle(5, 5),
    new Circle(2),
    new Rectangle(1, 3),
];

shapes.forEach(s => console.log(s.describe()))


// Interfaces
interface Printable {
    print() : string;
}

class Invoice implements Printable {

    id: number;
    total: number;

    constructor(id: number, total: number) {
        this.id = id;
        this.total = total;
    }
    
    print() : string {
        return `${this.id}: ${this.total}`
    }
}

export {};