class Stack<T> {
    private items: T[];

    constructor(items: T[]) {
        this.items = items;
    }

    public push(item: T) {
        this.items.unshift(item);
    }

    public pop() : T | undefined {
        return this.items.shift();
    }

    public display() : T[] {
        return this.items;
    }

}

const s1 = new Stack([1, 3, 4, 5, 6, 7]);
const s2 = new Stack(["one", "three", "four", "five", "six", "seven"]);

console.log(`Stack 1: ${s1.display()}`);
s1.push(4);
s1.push(1);
s1.push(11);
console.log(`Stack 1 post-pushes: ${s1.display()}`);

console.log(`Stack 1 popped element: ${s1.pop()}`);
console.log(`Stack 1 popped element: ${s1.pop()}`);
console.log(`Stack 1 popped element: ${s1.pop()}`);
console.log(`Stack 1 popped element: ${s1.pop()}`);


console.log(`\nStack 2: ${s2.display()}`);
s2.push("four");
s2.push("one");
s2.push("eleven");
console.log(`Stack 2 post-pushes: ${s2.display()}`);

console.log(`Stack 2 popped element: ${s2.pop()}`);
console.log(`Stack 2 popped element: ${s2.pop()}`);
console.log(`Stack 2 popped element: ${s2.pop()}`);
console.log(`Stack 2 popped element: ${s2.pop()}`);
