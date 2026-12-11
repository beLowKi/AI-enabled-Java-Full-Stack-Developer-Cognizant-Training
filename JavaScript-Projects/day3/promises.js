"use strict";

// Creating an asynchronous process
const myPromise = new Promise((res, rej) => {

    const payment = Boolean(Math.round(Math.random()));

    // Waits a second to simulate operation
    setTimeout(() => {
        
        if (payment) {
            res("Payment Successful");
    
        } else {
            rej("Payment Failed");
        }

    }, 1000);
    
});


myPromise
    // "then" calls the promise and handles its response
    .then((res) => {
        console.log(res);
    })

    // "catch" will handle rejections
    .catch((err) => {
        console.log(`Error occurred: ${err}`);
    });

console.log("Promise Started");
