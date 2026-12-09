// Factorial of a Number
"use strict";

function getFactorial(x) {

    // Factorial is undefined for negatives
    if ( x < 0 ) {
        return undefined;
    }
    
     let out = 1;

     for ( let i = 0; i < x; i++ ) {
        out *= (x - i);
     }
     
     return out;
}

const testVals = [1, 0, 5, 10, 4, -1];

for (const item of testVals) {
    console.log(`Factorial of ${item} is ${getFactorial(item)}`);
}

