interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

type Load = [number, string, number];


const inventory: LibraryItem[] = [];
let nextId = 1;


function addItem(item: NewItem) {
    const incoming: LibraryItem = {
        id: nextId++,
        title: item.title,
        author: item.author,
        copies: item.copies,
        isbn: item.isbn
    };

    inventory.push(incoming);
}

function updateItem(id: number, changes: ItemUpdate) {
    const index: number = inventory.findIndex(i => i.id === id);
    if ( index === -1 ) {
        return;
    }

    inventory[index] = { ...inventory[index], ...changes };
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
    return item[key];
}


addItem({
    title: "New Book",
    author: "Author",
    copies: 2,
});
addItem({
    title: "New Book 2 Electric Boogaloo",
    author: "Author 2",
    copies: 3,
    isbn: "1BD24"
});

inventory.forEach(i => console.log({
    ...i,
    isbn: (i.isbn === undefined) ? "N/A" : i.isbn
}));
