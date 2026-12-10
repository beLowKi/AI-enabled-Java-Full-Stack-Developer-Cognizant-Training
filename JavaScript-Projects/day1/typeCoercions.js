console.log("IMPLICIT COERCION");

// + sign does concatentation
let num = 3;
let str = "abc";
let res = num + str;
console.log(res);

// - sign does arithmatic
let x = "50";
let y = 10;
let sum = x - y;
console.log(sum);

// * and / both do arithmatic
let prod = x * y;
let div = x / y;
console.log("x * y: " + prod);
console.log("x / y: " + div);

let b = true;
let z = 4;
let res2 = b + z;
console.log("true + 4: " + res2);
console.log("Typeof of boolean plus number: " + typeof res2);

console.log("\nEXPLICIT CONVERSTION\n");

// String to number
let str1 = "100";
let num1 = Number(str1);
console.log("Typeof str1: " + typeof str1);
console.log("Typeof of num2: " + typeof num1);

// Number to Strign
let marks = 50;
let marksStr = String(marks);
console.log("Typeof marks: " + typeof marks);
console.log("Typeof of marksStr: " + typeof marksStr);

// Number to boolean
let bNum = 1;
let boolVal = Boolean(bNum);
console.log("Typeof bNum: " + typeof bNum);
console.log("Typeof of boolVal: " + typeof marksStr);
