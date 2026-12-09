var x = 1;
console.log(x);

if (true) {
    var x = 2;
    console.log(x);
}

console.log(x);

console.log("\nDemo of Let:");

let y = 10;
console.log(y);

if (true) {
    let y = 20;
    console.log(y);
}

console.log(y);

console.log("\n============ DATATYPES ============");

let n = 123;
console.log(n);

let m = 1.2313;
console.log(m);

// Dividing by 0 returns Infinity
console.log(n / 0);

console.log("Malcolm" / 2);

console.log("\n Embedded string");

let str = "Hello";
let str2 = ", World!";
let str3 = `We are going to embed another string that is -> ${str}${str2}`;
console.log(str3);

console.log("\nBooleans");

let b = true;
let c = false;
console.log(b);
console.log(c);
console.log(`b: ${b}, c: ${c}`);

let d = 2 > 3;
console.log(d);

let h = null;
console.log(h);

h = undefined;
console.log(h);
console.log(typeof undefined);

console.log(typeof 0);
console.log(typeof str);
console.log(typeof 10n);
console.log(typeof true);
console.log(typeof null);


