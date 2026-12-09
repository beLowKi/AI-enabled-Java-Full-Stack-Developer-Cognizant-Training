"use strict";

class Account {

    static bankName = "CitiBank";
    static numAccounts = 0;
    
    #balance;

    constructor(owner, initBalance = 0) {
        this.owner = owner;
        this.#balance = initBalance;
        Account.numAccounts++;
    }
    
    get balance () {
        return this.#balance;
    }

    deposit(amount) {
        if (amount <= 0) {
            console.error(`Invalid deposit amount: ${amount}`);
            return;
        }
        
        this.#balance += amount;
        console.log('Deposit successful');
    }

    withdraw(amount) {
        if (amount <= 0) {
            console.error(`Invalid withdraw amount: ${amount}`);
            return;
        }
        
        this.#balance -= amount;
        console.log('Withdrawal successful');
    }
    
    displayDetails() {
        console.log(`Bank name: ${Account.bankName} | Account num: ${Account.numAccounts} | Balance: ${this.#balance}`);
    }

}


class SavingsAccount extends Account {

    #rate;

    constructor(owner, initialBalance = 0, initialRate = 1.1) {
        super(owner, initialBalance);
        this.#rate = initialRate;
    }

    addInterest() {
        let interest = this.balance * this.#rate;
        this.deposit(interest);
    }
    
    displayDetails() {
        super.displayDetails();
        console.log(`Interest Rate: ${this.#rate}`);
    }
}


console.log("Testing Account:");

for (let i = 0; i < 5; i++) {
    const acc = new Account(`Account-Owner#${i}`, i * 100);
    acc.displayDetails();
}

console.log("\nTesting SavingsAccount");

for (let i = 0; i < 5; i++) {
    const acc = new SavingsAccount(`Account-Owner#${i}`, i * 100, Number(`1.${i}`));
    acc.displayDetails();
    console.log("Adding interest");
    acc.addInterest();
    acc.displayDetails();
    console.log();
}
