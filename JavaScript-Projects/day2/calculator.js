"use strict";

function add(x, y) {
    return x + y;
}

function subtract(x, y) {
    return x - y;
}

function multiply(x, y) {
    return x * y;
}

function divide(x, y) {
    return x / y;
}

function calculate(x, y, op) {
    return op(x, y);
}

console.log("Arithmetic Operations on 5 and 10:");
console.log(`\tAdding: ${calculate(5, 10, add)}`);
console.log(`\tSubtracting: ${calculate(5, 10, subtract)}`);
console.log(`\tMultiplying: ${calculate(5, 10, multiply)}`);
console.log(`\tDividing: ${calculate(5, 10, divide)}`);
