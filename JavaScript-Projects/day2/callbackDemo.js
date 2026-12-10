"use strict";

// Callback function
function greet() {
    console.log("Hello JavaScript");
}

// Higher-order function accepts another function as a parameter
function process(callback) {
    console.log("Process started");
    callback();
}

process(greet);
