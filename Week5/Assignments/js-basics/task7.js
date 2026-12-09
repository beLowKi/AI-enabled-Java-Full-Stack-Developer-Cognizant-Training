// Array Operations
"use strict";

function descArr(arr) {
    console.log(`Sum: ${arr.reduce((x, y) => x + y, 0)}`);
    console.log(`Largest: ${Math.max(...arr)}`);
    console.log(`Evens only: [${arr.filter((x) => x % 2 === 0)}]`);
}

const testVals = [
    [12, 123, 3, 5],
    [23, 931, 31, 2, -13, -2],
    [-2, 123, -13, 45],
];

for (const item of testVals) {
    console.log(`Original: [${item}]`);
    descArr(item);
    console.log();
}
