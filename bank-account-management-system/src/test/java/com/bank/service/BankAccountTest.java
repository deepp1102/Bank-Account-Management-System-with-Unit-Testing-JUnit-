package com.bank.service;

import com.bank.exception.InsufficientBalanceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("Deep", 1000);
    }

    @Test
    void shouldReturnInitialBalance() {
        assertEquals(1000, account.getBalance());
    }

    @Test
    void shouldDepositAmount() {
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    @Test
    void shouldWithdrawAmount() {
        account.withdraw(300);
        assertEquals(700, account.getBalance());
    }

    @Test
    void withdrawShouldFailWhenInsufficientBalance() {
        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(5000));
    }
}