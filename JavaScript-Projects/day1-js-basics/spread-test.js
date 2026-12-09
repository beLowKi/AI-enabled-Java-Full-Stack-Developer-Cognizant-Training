let marks = [80, 100, 86, 74];
let copiedMarks = [...marks];

console.log(`Marks: ${marks}`);
console.log(`copied Marks: ${copiedMarks}`);

let arr1 = [1, 2, 3, 4];
let arr2 = [10, 20, 30, 40];
let arr3 = [...arr1, ...arr2];
console.log(`Combined array: ${arr3}`);
console.log(`Max of array: ${Math.max(...arr3)}`);

