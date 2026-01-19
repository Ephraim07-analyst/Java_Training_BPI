package com.bpi.training.lecture.activity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) { super(message); }
}

class InsufficientFundsException extends Exception {
    private final double balance;
    private final double requestedAmount;
    public InsufficientFundsException(String message, double balance, double requestedAmount) {
        super(message);
        this.balance = balance;
        this.requestedAmount = requestedAmount;
    }
    public double getBalance() { return balance; }
    public double getRequestedAmount() { return requestedAmount; }
}

@FunctionalInterface
interface BankTestOperation {
    void execute() throws InvalidAmountException, InsufficientFundsException;
}

public class BankAccount {
    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private double balance = 10000.0;

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        logger.info("Withdrawal requested: ₱{}", amount);
        if (amount < 0) {
            logger.error("Invalid withdrawal amount: ₱{}", amount);
            throw new InvalidAmountException("Amount cannot be negative");
        }
        if (amount > balance) {
            logger.warn("Insufficient funds: ₱{} available", balance);
            throw new InsufficientFundsException("Insufficient funds for withdrawal", balance, amount);
        }
        balance -= amount;
        logger.info("Withdrawal completed: ₱{}, New balance: ₱{}", String.format("%.1f", amount), String.format("%.1f", balance));
    }

    public void deposit(double amount) throws InvalidAmountException {
        logger.info("Deposit requested: ₱{}", amount);
        if (amount <= 0) {
            logger.error("Invalid deposit amount: ₱{}", amount);
            throw new InvalidAmountException("Deposit amount must be positive");
        }
        if (amount > 50000) {
            logger.warn("Large deposit: ₱{} - requires verification", amount);
        }
        balance += amount;
        logger.info("Deposit completed: ₱{}, New balance: ₱{}", String.format("%.1f", amount), String.format("%.1f", balance));
    }

    public static void runTest(BankTestOperation operation, String operationName) {
        Logger logger = LoggerFactory.getLogger(BankAccount.class);
        try {
            operation.execute();
        } catch (InvalidAmountException e) {
            logger.error("{} failed: {}", operationName, e.getMessage());
            logger.error("", e);
        } catch (InsufficientFundsException e) {
            logger.error("{} failed: {}", operationName, e.getMessage());
            logger.error("", e);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        runTest(() -> account.deposit(5000), "Deposit");
        runTest(() -> account.withdraw(3000), "Withdrawal");
        runTest(() -> account.deposit(-500), "Deposit");
        runTest(() -> account.withdraw(20000), "Withdrawal");
        runTest(() -> account.deposit(60000), "Deposit");
    }
}
