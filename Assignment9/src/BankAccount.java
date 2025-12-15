import java.util.*;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 5000; // fixed balance

        try {
            System.out.print("Enter amount to withdraw: ");
            int amount = sc.nextInt();

            if (amount > balance) {
                throw new InsufficientFundsException("Not enough balance!");
            }

            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + balance);

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}

