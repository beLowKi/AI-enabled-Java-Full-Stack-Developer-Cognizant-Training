interface Employee {
    id?: number;
    name?: string;
    salary?: number;
    department?: string;
}

type CompleteEmployee = Required<Employee>;

// All properties required despite being optional
// in Employee because of the Utility type.
const employee : CompleteEmployee = {
    id: 1001,
    name: "R",
    salary: 400_000,
    department: "HR"
};
