"use strict";

function myFunc(a, b) {
    return a / b;
}

const myFuncVal = myFunc(10, 20);
console.log(`Result of function: ${myFuncVal}`);

// Function as expression
const square = function (x) {
    return x * x;
}

console.log(`'square' of 5: ${square(5)}`);

const arrowSquare = x => x * x;
console.log(`'arrowSquare' of 5: ${arrowSquare(5)}`);

// Function as a variable
function toCelsius(fahr) {
    return ( fahr - 32 ) * (5 / 9);
}

let tempFahr = 100;
let tempC = toCelsius(tempFahr);
console.log(`${tempFahr} Fahrenheit celsius is ${tempC}`);

console.log(`\nPrinting function: ${toCelsius}`);




