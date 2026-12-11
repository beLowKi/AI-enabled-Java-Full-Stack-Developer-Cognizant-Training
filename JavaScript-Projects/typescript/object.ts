class Person {
	name: string = "";
	age: number = 0;
    
    dipslayDetails: Function = () => {
        console.log(this.name);
    }
}

let myPerson: Person = new Person();
myPerson.name = "Malcolm";
myPerson.age = 22;
console.log(`Name: ${myPerson.name} | Age: ${myPerson.age}`);

myPerson.name = "Charlie";
myPerson.age = 30;

// Not accepted because it doesn't exist in defined class
// myPerson.phoneNumber = "111-222-3333";

console.log(`Name: ${myPerson.name} | Age: ${myPerson.age}`);
// console.log(myPerson["name"]);
myPerson.dipslayDetails();


let product: {
    productId: number,
    name: string,
    price: number,
} = {
    productId: 1,
    name: "Chips",
    price: 9.99
};
