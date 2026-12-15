export {};

// Create the log decorator
function log(
    originalMethod: any, 
    context: ClassMethodDecoratorContext
) {
    const methodName = String(context.name);

    // Return a replacement function that logs,
    // then calls originalMethod
    return function (this: any, ...args: any[]) {
        console.log(`${methodName} - ${args.join(", ")}`);
        return originalMethod(...args);
    };
}

// Create the Calculator class
class Calculator {
    @log
    static add(x: number, y: number): number {
        return x + y;
    }

    @log
    static multiply(x: number, y: number): number {
        return x * y;
    }

}


// Call the methods
console.log(Calculator.add(5, 10));
console.log(Calculator.multiply(5, 10));