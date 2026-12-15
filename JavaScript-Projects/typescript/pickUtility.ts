interface Employee {
    id?: number;
    name?: string;
    salary?: number;
    department?: string;
}

type PickedEmployee = Pick<Employee, "id" | "name">;

const pe: PickedEmployee = {
    id: 1001,
    name: "R",

    // Since this property isn't picked, it gives this error:
    // Error: Object literal may only specify known properties, and 'department' does not exist in type 'PickedEmployee'.
    // department: "HR"
};

console.log(JSON.stringify(pe, null, 2));
