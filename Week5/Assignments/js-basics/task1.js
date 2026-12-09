// Calculate Simple Interest
"use strict";

function calcInterest(principal, interestRate, time) {
    return ( principal * interestRate * time ) / 100;
}

const testVals = [
    [1000, 1.23, 5],
    [2500, 1.1, 10],
    [10000, 1.05, 20],
];

for (const item of testVals) {
    console.log(`\nCalculating Interest:
        Principal: ${item[0]}
        Interest Rate: ${item[1]}
        Time Period: ${item[2]}
        Calculated Interest: ${calcInterest(...item)}
    `);
}
