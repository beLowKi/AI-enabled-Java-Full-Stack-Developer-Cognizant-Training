export {};

// Part A: Numeric enums

// Task 1 Default numbering
enum Direction {
    Up,
    Down,
    Left,
    Right,
}

console.log("Directions");
console.log(`Direction.Up: ${Direction.Up}`);
console.log(`Direction.Down: ${Direction.Down}`);
console.log(`Direction.Left: ${Direction.Left}`);
console.log(`Direction.Right: ${Direction.Right}`);

// Task 2 Setting your own numbers

enum Priority {
    Low = 1,
    Medium,
    High,
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500,
}

console.log("\nPriority");
console.log(`Priority.Low: ${Priority.Low}`);
console.log(`Priority.Medium: ${Priority.Medium}`);
console.log(`Priority.High: ${Priority.High}`);

console.log("\nHttpStatus");
console.log(`HttpStatus.OK: ${HttpStatus.OK}`);
console.log(`HttpStatus.NotFound: ${HttpStatus.NotFound}`);
console.log(`HttpStatus.ServerError: ${HttpStatus.ServerError}`);

// Task 3 Reverse mapping
console.log("\nReverse -> Direction.2:", Direction[2]);
console.log("Saved value", 3, "means:", Priority[3]);

// Task 4 Using a numeric enum in a function
function isUrgent(priority: Priority): boolean {
    return priority >= Priority.High;
}

console.log("Priority.Low Is Urgent:", isUrgent(Priority.Low));
console.log("Priority.High Is Urgent:", isUrgent(Priority.High));

// This still compiles but gives this error.
// Error: Argument of type '"High"' is not assignable
// to parameter of type 'Priority'.
// isUrgent("High");

// Part B: String enums

console.log();

// Task 5: A string enum

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED",
}

let oStatus: OrderStatus = OrderStatus.Pending;
oStatus = OrderStatus.Shipped;
console.log(`Order Status: ${oStatus}`);

// Still compiles but gives this error
// Error: Type '"SHIPPED"' is not assignable to type 'OrderStatus'.
// oStatus = "SHIPPED";

// Task 7 Listing the values
console.log("\nValues of OrderStatus", Object.values(OrderStatus));
console.log("Keys of Direction:", Object.keys(Direction));
console.log(
    "Non-numeric keys of Direction:",
    Object.keys(Direction).filter((x) => isNaN(Number(x))),
);
console.log();

// Task 8
function toOrderStatus(input: String): OrderStatus | undefined {
    switch (input) {
        case OrderStatus.Pending:
            return OrderStatus.Pending;

        case OrderStatus.Delivered:
            return OrderStatus.Delivered;

        case OrderStatus.Shipped:
            return OrderStatus.Shipped;

        default:
            return undefined;
    }
}

console.log("OrderStatus of 'DELIVERED':", toOrderStatus("DELIVERED"));
console.log("OrderStatus of 'DELIVERED':", toOrderStatus("LOST"));

// Think about it response
/*

Numeric enums make the most sense if the value never needs to be
human-readable; e.g., an enum like Direction which you're only using
internally for, say, labeling the direction the player is facing
in a game. String enums are better suited for scenarios
in which the value of the enum is going to be seen by a human
and thus should be more understandable than a number. 

*/
