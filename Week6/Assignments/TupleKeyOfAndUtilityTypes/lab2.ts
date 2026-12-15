interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

type ProductKeys = keyof Product;

function displayProductProperty(p: Product, k: ProductKeys) {
    return p[k];
}

console.log(displayProductProperty(
    {
        id: 1001,
        name: "Chips",
        price: 8.99,
        category: "Food"
    },
    "name"
));
