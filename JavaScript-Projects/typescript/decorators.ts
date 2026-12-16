// Class decorator
function EmployeeInfo(constructor: Function) {
    console.log("Employee class decorator has been executed");
}

// Method decorator
function ExecutionLogger(
    originalMethod: any,
    context: ClassMethodDecoratorContext,
) {
    return function (this: any, ...args: any[]) {
        console.log("Method decorator executed");
        console.log(`Method name: ${String(context.name)}`);
        console.log(`Argument count: ${args.length}`);
        console.log(`Arguments received: ${args}`);

        return originalMethod.call(this, args);
    };
}

@EmployeeInfo
class Employee {
    id: number;
    name: string;
    department: string;

    constructor(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @ExecutionLogger
    displayDetails() {
        console.log(
            `ID: ${this.id} | Name: ${this.name} | Department: ${this.department}`,
        );
    }

    @ExecutionLogger
    changeDepartment(to: string) {
        this.department = to;
    }
}

const e1 = new Employee(1001, "Mark", "HR");
e1.displayDetails();
console.log();

e1.changeDepartment("Engineering");
