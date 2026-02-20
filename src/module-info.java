import java.util.*;

abstract class BankApp {
    protected double balance;       // current balance
    protected String cname = "ram"; // customer name
    protected String accno = "111"; // account number

    public BankApp(double openingBalance) {
        this.balance = openingBalance;
    }

    // Abstract method to perform a balance-related operation (e.g., withdraw)
    public abstract void balance(double amount);

    // Prints customer details
    public void customerDetails() {
        System.out.println("Customer: " + cname + " | Account: " + accno);
    }

    // Helper to show current balance
    public void showBalance() {
        System.out.println("Current balance: " + balance);
    }
}

class ViewALL extends BankApp {
    private final double withdraw = 1000;

    public ViewALL(double openingBalance) {
        super(openingBalance);
    }

    @Override
    public void balance(double amount) {
        // If you want to use the passed 'amount' as the withdrawal value, uncomment:
        // double toWithdraw = amount;
        // If you want to always withdraw a fixed 1000, keep 'withdraw'
        double toWithdraw = (amount > 0) ? amount : withdraw;

        if (toWithdraw > balance) {
            System.out.println("Insufficient balance");
            return;
        }

        balance = balance - toWithdraw;
        System.out.println("Withdrawn: " + toWithdraw);
        System.out.println("Balance is: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create an account with an opening balance
        ViewALL account = new ViewALL(5000);

        // Show customer details and initial balance
        account.customerDetails();
        account.showBalance();

        // Try withdrawing default 1000 (because we pass 0 or negative)
        account.balance(0);

        // Try withdrawing a custom amount
        account.balance(3000);

        // Attempt to overdraw
        account.balance(2000);
    }
}}