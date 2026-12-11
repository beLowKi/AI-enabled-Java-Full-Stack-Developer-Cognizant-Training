const myArr = [1, 2, 3, 4];
console.log(`myArr before pushing 5: ${myArr}`);

myArr.push(5);
console.log(`myArr after pushing 5: ${myArr}`);

myArr.pop();
console.log(`myArr after pop: ${myArr}`);

myArr.shift();
console.log(`myArr after shift: ${myArr}`);

myArr.unshift(0);
console.log(`myArr after unshifting 0: ${myArr}`);

myArr.splice(1, 2, 5);
console.log(`myArr after splice: ${myArr}`);

myArr.sort((x, y) => y - x);
console.log(`myArr after sort: ${myArr}`);

myArr.reverse();
console.log(`myArr after reversing: ${myArr}`);

console.log("\nThese methods are non-mutating");
let myArr2 = [1, 2, 3, 4];
let doubleArr = myArr2.map((x) => x * 2);
console.log(`Original Array: ${myArr2}`);
console.log(`Doubled Array: ${doubleArr}`);

let filteredArr = myArr2.filter((x) => x > 2);
console.log(`Original Array: ${myArr2}`);
console.log(`Filtered Array: ${filteredArr}`);

let slicedArr = myArr2.slice(1, 3);
console.log(`Original Array: ${myArr2}`);
console.log(`Slice[1,3) Array: ${slicedArr}`);

let myArr3 = myArr.concat(myArr2);
console.log(`Array A: ${myArr}`);
console.log(`Array B: ${myArr2}`);
console.log(`Array A.concat(B): ${myArr3}`);

let sum = myArr3.reduce((x, y) => x + y, 0);
console.log("Sum of Array elements: " + sum);

let result = myArr3.find((x) => x > 2);
console.log(`First element greater than 2 in myArr3: ${result}`);

let randomArr = [1, 123, 32, 165, 38];
let toSortedArr = randomArr.toSorted((x, y) => x - y);
console.log(`Original: ${randomArr}`);
console.log(`Sorted copy: ${toSortedArr}`);

let toReversedArr = randomArr.toReversed();
console.log(`Reversed: ${toReversedArr}`);

console.log(toReversedArr[0]);

