package BankingSystemOOP;

import java.io.Serializable;
import java.util.ArrayList;

public class Customer implements Serializable {
    private static int counter = 1;
    private int id;
    private String name;
    private ArrayList<BankAccount> accounts;

    public Customer(String name) {
        this.id = counter++;
        this.name = name;
        accounts = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("Account added successfully");
    }

    public double getTotalBalance() {
        double total = 0;
            for (BankAccount account : accounts) {
                total += account.getBalance();
            }
        return total;
    }

    @Override
    public String toString() {
        return "Customer ID: " + id + " | Name: " + name + " | Total Balance: " + getTotalBalance();
    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }
}
