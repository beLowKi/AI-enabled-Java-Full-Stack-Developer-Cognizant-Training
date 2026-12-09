/**
 * AI-generated file showcasing first-class functions in JavaScript.
 * 
 * Prompt used:
 * 
 * Create a simple JavaScript file that showcases first-class functions. 
 * Add comments explaining key parts. Output to js-basics/first-class-functions.js. Do not edit any other files.
 */

// In JavaScript, functions are first-class values: they can be stored in
// variables, passed to other functions, and returned from functions.
"use strict";

// Store a function in a variable.
const greet = (name) => `Hello, ${name}!`;

// Pass a function as an argument (here, as a callback).
function useGreeting(name, greetingFunction) {
  return greetingFunction(name);
}

console.log(useGreeting("Avery", greet));

// Return a function from another function.
function makeMultiplier(factor) {
  return (number) => number * factor;
}

const double = makeMultiplier(2);
console.log(double(5));

// Functions can also be stored in collections and used as callbacks.
const numbers = [1, 2, 3];
const doubledNumbers = numbers.map(double);
console.log(doubledNumbers);
