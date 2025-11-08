package BankingSystemOOP;

import java.io.Serializable;

public class BankAccount implements Serializable {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account Holder: " + accountHolder + " Account Number: " + accountNumber;
    }

    public void deposit(double amount) {
        if(amount < 0) {
            System.out.println("Invalid amount");
        } else {
            this.balance += amount;
            System.out.println("$" + amount + " deposited successfully");
        }
    }

    public void withdraw(double amount) {
        if(amount < 0 && amount > balance) {
            System.out.println("Invalid amount");
        } else {
            this.balance -= amount;
            System.out.println("$" + amount + " withdrawn successfully");
        }
    }
}
