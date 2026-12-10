"use strict";

const hello = "Hello, World!";
console.log(hello);

try {
    failsWhenStrict = "World, Hello!";
    console.log(failsWhenStrict);

} catch (err) {
    console.log(`Error: ${err.message}`);
}
