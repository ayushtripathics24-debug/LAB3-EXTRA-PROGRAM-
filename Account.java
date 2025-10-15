import java.util.Scanner;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();

        System.out.print("Enter initial balance: ");
        double accBalance = scanner.nextDouble();

        Account acc = new Account(accNumber, accBalance);

        System.out.println("\nAccount created successfully!");
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());

        scanner.nextLine();  

        System.out.print("\nEnter new account number to update: ");
        String newAccNumber = scanner.nextLine();
        acc.setAccountNumber(newAccNumber);

        System.out.print("Enter new balance to update: ");
        double newBalance = scanner.nextDouble();
        acc.setBalance(newBalance);

        System.out.println("\nUpdated Account Details:");
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());

        scanner.close();
    }
}
