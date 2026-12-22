
import java.util.*;

class Account {
    double amount = 5000;

    void addMoney(double value) {
        if (value > 0) {
            amount += value;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    void takeMoney(double value) {
        if (value <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (value > amount) {
            System.out.println("Insufficient funds!");
        } else {
            amount -= value;
            System.out.println("Withdrawal successful!");
        }
    }

    void showBalance() {
        System.out.println("Available Balance: Rs." + amount);
    }
}

class ATMSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account user = new Account();

        int option;

        do {
            System.out.println("\n--- ATM SERVICES ---");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");

            System.out.print("Select an option: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    user.addMoney(input.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    user.takeMoney(input.nextDouble());
                    break;

                case 3:
                    user.showBalance();
                    break;

                case 4:
                    System.out.println("Thank you! Visit again.");
                    break;

                default:
                    System.out.println("Please select a valid option.");
            }

        } while (option != 4);

        input.close();
    }
}
