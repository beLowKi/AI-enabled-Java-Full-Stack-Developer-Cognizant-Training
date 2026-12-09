// Reverse a String
"use strict";

function reverseStr(str) {
    let out = '';

    for ( let i = str.length - 1; i >= 0; i-- ) {
        out += str.at(i);
    }

    return out;

}


const testVals = ["Hello, World!", "Goodbye", "Cognizant"];

for (const item of testVals) {
    console.log(`Reverse of '${item}' => ${reverseStr(item)}`);
}
