// Count Vowels
"use strict";

function vowelCount(str) {
    let count = 0;

    for (const c of str) {
        if ( ['a', 'e', 'i', 'o', 'u', 'y'].includes(c.toLowerCase()) ) {
            count++;
        }
    }
    
    return count;
    
}


const testVals = ["Hello, World!", "Goodbye", "Cognizant", "AEIOU"];

for (const item of testVals) {
    console.log(`Number of vowels in '${item}': ${vowelCount(item)}`);
}
