// Even or Odd
"use strict";

function isEven(x) {
    return ( x % 2 ) === 0;
}


const testVals = [12, 33, 1983, 12, 0, 12];

for (const item of testVals) {
    console.log(`${item} is even?: ${isEven(item)}`);
}
