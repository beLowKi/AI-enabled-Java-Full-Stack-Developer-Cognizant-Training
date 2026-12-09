// Student Object
"use strict";

class Student {

    constructor(name, rollNo, marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    getAverage() {
        return this.marks.reduce((x, y) => x + y, 0) / this.marks.length;
    }
    
}


const testVals = [
    ["Malcolm", 1, [95, 90, 85, 100]],
    ["Cassandra", 2, [88, 70, 100, 69]],
    ["Bill", 3, [90, 94, 55, 77]],
];

for (const item of testVals) {
    const student = new Student(...item);
    console.log(`${student.name} | RollNo.: ${student.rollNo} | Avg Marks: ${student.getAverage()}`);
}

