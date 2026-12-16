interface UserInterface {
    id: number;
    name: string;
}

type UserType = {
    id: number;
    name: string;
};

const user1: UserInterface = { id: 240, name: "Walter" };
const user2: UserType = { id: 400, name: "White" };
const user3: UserInterface = user2;
const user4: UserType = user1;

for (const user of [user1, user2, user3, user4]) {
    console.log(user);
}

// Things only types can do
console.log();

// union
type id = string | number;
const id1: id = "9835-A";
const id2: id = "9154-B";
console.log(id1);
console.log(id2);

// Literal union
type Status = "ACTIVE" | "INACTIVE" | "BANNED";

const status1: Status = "BANNED";

// Error: Type '"INVALID"' is not assignable to type 'Status'.
// const status2: Status = "INVALID";

type Point = [x: number, y: number];
const src: Point = [0, 1];
console.log(src);

console.log("\nFunction Type\n---");
type Greeter = (name: string) => string;
const greet: Greeter = (name) => `Hello ${name}`;

console.log(greet("Malcolm"));

console.log("\nRead-Only Interfaces\n---");
interface Order {
    readonly id: string;
    readonly createdAt: Date;
    status: "PENDING" | "SHIPPED" | "CANCELLED";
    notes: string // Optional property
}

const order1 : Order = {
    id: "UM120012",
    createdAt: new Date(),
    status: "PENDING",
    notes: "Checked"
}

console.log(order1);

order1.status = 'SHIPPED';
order1.notes = "Checked";

console.log(order1);

