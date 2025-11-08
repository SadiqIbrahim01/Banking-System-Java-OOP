package BankingSystemOOP;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double interestRate) {
        super(accountNumber, accountHolder);
        this.interestRate = 2.00;
    }

    @Override
    public void withdraw(double amount) {
        double minBalance = 500;
        if(getBalance() - amount < minBalance) {
            System.out.println("Balance cannot be less than $500");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw Successful");
        }
    }

    public void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.println("Interest of $" + interest + " added. New balance is $" + getBalance());
    }
}
