interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

type UpdateBook = Partial<Book>;

const book : Book = {
    id: 100,
    title: "My Book",
    author: "Me",
    price: 9.99
};

const updateBook : UpdateBook = {
    price: 5.99
};

console.log(updateBook);
