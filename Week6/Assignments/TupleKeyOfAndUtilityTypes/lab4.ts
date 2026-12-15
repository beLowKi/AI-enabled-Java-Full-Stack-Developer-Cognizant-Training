interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

type CustomerId = Pick<Customer, "id" | "email">
type SecureCustomer = Omit<Customer, "password">;

const cid : CustomerId = {
    id: 100,
    email: "123@gmail.com"
};

const secure : SecureCustomer = {
    id: 100,
    name: "M",
    email: "123@gmail.com"
};

console.log(cid);
console.log(secure);
