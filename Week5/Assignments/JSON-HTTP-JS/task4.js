// Create a Promise - Check Stock
"use strict";

const stock = {
	pen: 10,
	book: 3,
	bag: 0,
};

function checkStock(item, qty) {
	return new Promise((res, rej) => {
		setTimeout(() => {
			// Enough items in stock
			if (item in stock && stock[item] >= qty) {
				res(`${qty} ${item}(s) available`);
			} else {
				rej(new Error(`Out of stock: ${item}`));
			}
		}, 1000);
	});
}

console.log("Checking stock...");

// The messages for all these calls display in the order
// they're called because they all experience the same 1-second timeout.
checkStock("pen", 5)
	.then((res) => {
		console.log(res);
	})
	.catch((err) => {
		console.error(err.message);
	});

checkStock("book", 5)
	.then((res) => {
		console.log(res);
	})
	.catch((err) => {
		console.error(err.message);
	});

checkStock("car", 10)
	.then((res) => {
		console.log(res);
	})
	.catch((err) => {
		console.error(err.message);
	});
