package com.bank.app;

import com.bank.service.BankAccount;

public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Deep", 1000);

        account.deposit(500);
        account.withdraw(200);

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Current Balance: " + account.getBalance());

        System.out.println("\nTransaction History:");
        account.getTransactionHistory()
               .forEach(System.out::println);
    }
}