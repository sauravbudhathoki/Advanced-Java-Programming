package corejava.q1_bank_exception;

public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        System.out.println("Current balance is: " + balance);

        if (amount > balance) {
            throw new InsufficientBalanceException("Withdrawal failed! Insufficient balance.\nAvailable Balance is: " + balance);

        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }
}