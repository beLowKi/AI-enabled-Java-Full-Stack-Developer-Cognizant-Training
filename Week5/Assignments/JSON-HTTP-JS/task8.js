// Fetch POST - Create a Post
"use strict";

fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: new Headers({ "content-type": "application/json" }),
    body: JSON.stringify({
        title: "New Post", 
        body: "This is a new Post about nothing",
        userId: 1
    })
})
    .then((res) => {
        console.log("Response Status:", res.status);
        return res.json();
    })
    .then((post) => {
        console.log('JSON received:', post);
        console.log(`\nID: ${post.id}`);
        
    })
    .catch((err) => console.error(err.message));
