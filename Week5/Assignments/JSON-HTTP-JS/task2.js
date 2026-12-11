// Valid or Invalid JSON?
"use strict";

function isValidJSON(text) {
    try {
        JSON.parse(text);
    } catch (err) {
        console.error(`Invalid JSON text: ${text}`);
        return false;
    }

    return true;
}


const text1 = '{"name": "Asha", "age": 25}';

// This uses single quotes instead of double quotes
const text2 = "{'name': 'Asha'}";

// This has an extra comma after "25"
const text3 = '{"name": "Asha", "age": 25,}';
const text4 = '[1, 2, 3]';

// This doesn't double quote "name"
const text5 = '{name: "Asha"}';

for (const item of [text1, text2, text3, text4, text5]) {
    console.log(`${item} is valid JSON?: ${isValidJSON(item)}\n`);
}
