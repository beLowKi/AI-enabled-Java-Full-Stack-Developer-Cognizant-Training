// JSON Round Trip
"use strict";

const product = {
    id: 1,
    name: "Chips",
    price: 6.99,
    inStock: true,
    tags: ["Food", "Snacks"],
    createdOn: new Date(),
    discount: undefined,


    getLabel: function() {
        return this.name;
    }
};

console.log('Product', product, '\n');

const jsonStr = JSON.stringify(product, null, 4);
console.log(`Stringified:\n${jsonStr}`);

// 'getLabel' and 'discount aren't included in reparsed.
// 'createdOn' is convered to String.
const reparsed = JSON.parse(jsonStr);
console.log(`Re-parsed:`, reparsed);

