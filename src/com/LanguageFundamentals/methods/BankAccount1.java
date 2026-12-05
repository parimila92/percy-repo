package com.LanguageFundamentals.methods;

class BankAccount1 {

    double balance = 10000;

    // 1. No Return + No Parameters
    void welcomeMessage() {

        System.out.println("Welcome to VCube Bank");
    }

    // 2. No Return + With Parameters
    void deposit(double amount) {

        balance = balance + amount;

        System.out.println("Amount Deposited: " + amount);
    }

    // 3. With Return + No Parameters
    double getBalance() {

        return balance;
    }

    // 4. With Return + With Parameters
    double withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            return balance;

        } else {

            System.out.println("Insufficient Balance");
            return balance;
        }
    }

    public static void main(String[] args) {

        BankAccount1 account = new BankAccount1();

        account.welcomeMessage();

        account.deposit(5000);

        System.out.println(
            "Current Balance: " + account.getBalance()
        );

        double remainingBalance = account.withdraw(3000);

        System.out.println(
            "Remaining Balance: " + remainingBalance
        );
    }
}


