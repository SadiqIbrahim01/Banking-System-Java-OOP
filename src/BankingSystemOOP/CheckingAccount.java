package BankingSystemOOP;

public class CheckingAccount extends BankAccount {
    private double transactionLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double transactionLimit) {
        super(accountNumber, accountHolder);
        this.transactionLimit = transactionLimit;
    }

    @Override
    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if(amount > getBalance()) {
            System.out.println("Insufficient funds");
        } else if(amount > transactionLimit) {
            double fee = 1000;
            setBalance(getBalance() - (amount + fee));
            System.out.println("Withdraw Successful");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw Successful");
        }
    }
}
