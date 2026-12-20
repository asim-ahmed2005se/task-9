import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("Alex", 1000.0);
        boolean running = true;

        System.out.println("=== Java Exception Handling Demonstration ===");
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: $" + account.getBalance());

        try {
            while (running) {
                System.out.println("\nChoose an operation:");
                System.out.println("1. Withdraw Money (Tests Custom & IllegalArgument Exceptions)");
                System.out.println("2. Split a Bill (Tests ArithmeticException)");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                try {
                    int choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter withdrawal amount: ");
                            double amount = scanner.nextDouble();
                            account.withdraw(amount);
                            break;

                        case 2:
                            System.out.print("Enter total bill amount (integer): ");
                            int bill = scanner.nextInt();
                            System.out.print("Enter number of people: ");
                            int people = scanner.nextInt();
                            account.calculateSplitPayment(bill, people);
                            break;

                        case 3:
                            running = false;
                            System.out.println("Exiting application...");
                            break;

                        default:
                            System.out.println("Invalid option. Please select 1, 2, or 3.");
                    }
                } catch (InsufficientFundsException e) {
                    System.out.println("[Custom Exception Caught] " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("[IllegalArgumentException Caught] " + e.getMessage());
                } catch (ArithmeticException e) {
                    System.out.println("[ArithmeticException Caught] Cannot divide a bill among zero people.");
                } catch (InputMismatchException e) {
                    System.out.println("[InputMismatchException Caught] Invalid input. Please enter numeric values only.");
                    scanner.nextLine();
                } catch (Exception e) {
                    System.out.println("[General Exception Caught] " + e.getMessage());
                }
            }
        } finally {
            scanner.close();
            System.out.println("\n[Finally Block Executed] Scanner resource closed safely.");
        }
    }
}
//branch 2 commit 2