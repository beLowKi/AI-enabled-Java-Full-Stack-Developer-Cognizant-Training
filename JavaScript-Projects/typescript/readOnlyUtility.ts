interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
};

const e1 : Readonly<Employee> = {
    id: 500,
    name: "R",
    salary: 500_000,
    department: "HR"
};

// Error: Cannot assign to 'name' because it is a read-only property.
// e1.name = "Hello World!";

