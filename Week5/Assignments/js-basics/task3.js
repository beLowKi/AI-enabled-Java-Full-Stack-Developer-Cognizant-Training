// Largest of Three Numbers
"use strict";

function getLargest(...numbers) {
    return Math.max(...numbers);
}

const testVals = [
    [12, 123, 3, 5],
    [23, 931, 31, 2, -13, -2],
    [-2, 123, -13, 45],
];

for (const item of testVals) {
    console.log(`Array: [${item}]; Max: ${getLargest(...item)}`);
}
