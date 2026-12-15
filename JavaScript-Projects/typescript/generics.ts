
// Displays any value using 'any' catch-all type
function displayAny(value: any) {
    return value;
}

const r1 = displayAny(1);
console.log(typeof r1);
console.log(r1);


// Displays any value using generics
function displayAnyWGenerics<T>(value : T) {
    return value;
}

const r2 = displayAnyWGenerics("Hello, World!");
console.log(typeof r2);
console.log(r2);

const r3 = displayAnyWGenerics<Object>(5);
console.log(typeof r3);
console.log(r3);


function getFirst<T>(items: T[]) : T | undefined {
    return items[0];
}

console.log(getFirst(["Hello", ",", " World!"]));
console.log(getFirst([3, 4, 1, 3]));
console.log(getFirst([]));


// Function to get the length of passed array of T type
// function getLength<T>(arr: T[]): number {
//     return arr.length;
// }

// function getLength<T extends { length: number }>(input : T) {
//     return input.length;
// }

function getLongest<
    T extends {length: number},
    U extends {length: number}
>(first: T, second: U): T | U {
    return ( first.length > second.length )
        ? first
        : second;
}

console.log(getLongest("Three", "Two"));
console.log(getLongest("Hello, World", [1, 2, 3]));


// Default generic type
interface Container<T = string> {
    value: T;
}

// Without a generic, defaults to string as  configured above
const stringContainer: Container = {
    value: "Hello, World!"
};

console.log(JSON.stringify(stringContainer, null, 2));


// Can still specify a different generic
const numberContainer: Container<number> = {
    value: 123
};

console.log(JSON.stringify(numberContainer, null, 2));
