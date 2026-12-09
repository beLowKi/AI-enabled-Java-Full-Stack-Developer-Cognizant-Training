// Grade Calculator
"use strict";

function calcGrade(marks) {
    switch (true) {
        case ( marks >= 90 ):
            return 'A';

        case ( marks >= 75 ):
            return 'B';

        case ( marks >= 50 ):
            return 'C';

        default:
            return 'Fail';
    }
}

const testVals = [90, 95, 75, 60, 80, 50, 40, 0, 100];

for (const item of testVals) {
    console.log(`Grade of ${item} is ${calcGrade(item)}`);
}
