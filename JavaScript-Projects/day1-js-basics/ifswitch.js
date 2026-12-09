
console.log("FUNCTIONS");

function getExperienceLevelIf(experience) {
    if ( experience < 1 ) {
        return "Beginner";
    }
    
    if ( experience < 3 ) {
        return "Intermediate";
    }

    if ( experience < 5 ) {
        return "Experienced";
    }
    
    return "Expert";
}

console.log("\nTesting with if statements");
console.log(getExperienceLevelIf(0));
console.log(getExperienceLevelIf(1));
console.log(getExperienceLevelIf(2));
console.log(getExperienceLevelIf(3));
console.log(getExperienceLevelIf(4));
console.log(getExperienceLevelIf(5));


function getExperienceSwitch(experience) {
    switch (true) {
        case ( experience < 1 ):
            return "Beginner";

        case ( experience < 3 ):
            return "Intermediate";

        case ( experience < 5 ):
            return "Experienced";

        default:
            return "Expert";
    }
}

console.log("\nTesting with switch");
console.log(getExperienceSwitch(0));
console.log(getExperienceSwitch(1));
console.log(getExperienceSwitch(2));
console.log(getExperienceSwitch(3));
console.log(getExperienceSwitch(4));
console.log(getExperienceSwitch(5));

console.log("\nIF STATEMENTS");


for (let i = 0; i < 5; i++) {
    console.log(i);
}

try {
    console.log(`\nPost-loop: ${i}`);
} catch (err) {
    console.log("Error occurred");
}

