// Read Nested JSON
"use strict";

let orderJSON = `
    {
        "orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},
        "items": [
            {"item": "Pen", "price": 20, "qty": 5},
            {"item": "Book", "price": 350, "qty": 2},
            {"item": "Bag", "price": 900, "qty": 1}
        ]
    }`;

const order = JSON.parse(orderJSON);
console.log(`Order for ${order.customer.name} going to ${order.customer.city}   

    ITEMS:
    ${order.items.map((item, index) => {
    let str = ( index > 0 ) ? '\n' : '';
    return str + `\t${item.item} x ${item.qty} = ₹${item.price * item.qty}`;
})}

    TOTAL: ₹${order.items.reduce((x, y) => x + (y.price * y.qty), 0)}
`);

// Adding status property
order.status = 'PLACED';

// Re-stringifying
orderJSON = JSON.stringify(order, null, 2);
console.log('\nRe-stringified\n', orderJSON);
