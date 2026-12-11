// Promise Chaining - Checkout Flow
"use strict";

// Logging in a user and returning their full details
function login(username) {
	return new Promise((res, rej) => {
		setTimeout(() => {
			if (username.length <= 0) {
				rej("Username is empty");
			} else {
				res({
					id: 1,
					username,
				});
			}
		}, 500);
	});
}

// Simulates getting a user's cart
function getCart(user) {
	return new Promise((res, rej) => {
		setTimeout(() => {
			res([
				{ name: "Chips", price: 2.99 },
				{ name: "Headphones", price: 50.99 },
				{ name: "Oatmeal Creampies", price: 8.99 },
			]);
		}, 500);
	});
}

// Simulates placing an order for a cart and getting a receipt
function placeOrder(cart) {
	return new Promise((res, rej) => {
		setTimeout(() => {
			res({
				numItems: cart.length,
				total: Number(cart.reduce((p, item) => p + item.price, 0).toFixed(2)),
			});
		}, 500);
	});
}

const username = "mmarberry";

console.log("Process cart of", username);

login(username)
    .then((user) => getCart(user))
    .then((cart) => placeOrder(cart))
    .then((receipt) => console.log("Receipt:", receipt))
    .catch((err) => {
        console.error("Error:", err);
    });
