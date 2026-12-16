// A typeguard is a runtime check that TypeScript understands

function formatValue(value: string | number) : string | number {
    if (typeof value === "string") {
        return value.toUpperCase();
    }

    return value.toFixed(2);
}


console.log(formatValue("sega saturn"));
console.log(formatValue(1971.234));


function describeError(err: unknown) : string {
    if (err instanceof TypeError) {
        return "TypeError: " + err.message;
    }
    if (err instanceof Error) {
        return "Error: " + err.message;
    }
    
    // return describeError(new TypeError(`Not a TypeError: ${err}`));
    return "Not an Error";
}


console.log(describeError(new TypeError("Wrong Type")));
console.log(describeError(new Error("JavaScript is fun to use")));
console.log(describeError("TypeScript is much better than JavaScript"));


function formatDate(input: Date | string) : string {
    if (input instanceof Date) {
        return input.toDateString();
    }

    return input;
}

console.log(formatDate(new Date()));
console.log(formatDate("21st Night of September"));

