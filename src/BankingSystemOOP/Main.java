package BankingSystemOOP;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = FileManager.loadBankData();
        boolean running = true;

        while (running) {
            System.out.println("===== Welcome to the Bank Management System =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Apply Interest (Savings)");
            System.out.println("6. Display All Customers");
            System.out.println("7. Find Customer by ID");
            System.out.println("0. Exit & Save");
            System.out.print("Select an Option: ");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter customer name: ");
                    String name = input.nextLine();
                    Customer customer = new Customer(name);
                    bank.addCustomer(customer);
                }

                case 2 -> {
                    System.out.print("Enter customer ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    Customer found = null;
                    for (Customer customer : bank.getCustomers()) {
                        if (customer.getId() == id) {
                            found = customer;
                        }
                    }
                    if (found == null) {
                        System.out.println("Customer not found!");
                        break;
                    }

                    System.out.print("Enter account type (1 = Savings, 2 = Checking): ");
                    int accountType = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter account number: ");
                    String accountNumber = input.nextLine();
                    if (accountType == 1) {
                        found.addAccount(new SavingsAccount(accountNumber, found.getName(), 2.0));
                    } else {
                        System.out.print("Enter transaction limit: ");
                        double transactionLimit = input.nextDouble();
                        found.addAccount(new CheckingAccount(accountNumber, found.getName(), transactionLimit));
                    }

                }

                case 3 -> {
                    System.out.print("Enter customer ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    Customer customer = findCustomer(bank, id);
                    if(customer == null) break;

                    System.out.print("Enter account number: ");
                    String accountNumber = input.nextLine();
                    BankAccount account = findAccount(customer, accountNumber);
                    if(account == null) break;
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = input.nextDouble();
                    account.deposit(depositAmount);
                }

                case 4 -> {
                    System.out.print("Enter customer ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    Customer customer = findCustomer(bank, id);
                    if(customer == null) break;

                    System.out.print("Enter account number: ");
                    String accountNumber = input.nextLine();
                    BankAccount account = findAccount(customer, accountNumber);
                    if(account == null) break;

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = input.nextDouble();
                    account.withdraw(withdrawAmount);
                }

                case 5 -> {
                    System.out.print("Enter customer ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    Customer customer = findCustomer(bank, id);
                    if(customer == null) break;

                    for (BankAccount account : customer.getAccounts()) {
                        if(account instanceof SavingsAccount savingsAccount) {
                            savingsAccount.applyInterest();
                        }
                    }
                }

                case 6 -> {
                    bank.displayAllCustomers();
                }

                case 7 -> {
                    System.out.print("Enter customer ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    bank.findCustomerById(id);
                }

                case  0 -> {
                    FileManager.saveBankData(bank);
                    System.out.println("Exiting...goodbye!");
                    running = false;
                }

                default ->
                    System.out.println("Invalid option! Try again!");
            }
        }
        input.close();
    }
    public static Customer findCustomer(Bank bank, int id) {
        for (Customer customer : bank.getCustomers()) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        System.out.println("Customer not found");
        return null;
    }

    public static BankAccount findAccount(Customer customer, String accountNumber) {
        for (BankAccount account : customer.getAccounts()) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        System.out.println("Account not found");
        return null;
    }
}
