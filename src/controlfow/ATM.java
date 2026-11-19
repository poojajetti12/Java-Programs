package controlfow;
import java.util.Scanner;
public class ATM {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin, choice;
        int balance = 10000;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter PIN: ");
            pin = sc.nextInt();

            if (pin == 1234) {
                System.out.println("Login Successful!");

                for (int j = 1; j <= 10; j++) {
                    System.out.println("1. Balance");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Exit");

                    choice = sc.nextInt();

                    if (choice == 1)
                        System.out.println("Balance: " + balance);

                    else if (choice == 2) {
                        System.out.print("Enter amount: ");
                        int amount = sc.nextInt();

                        if (amount > 0 && amount <= balance) {
                            balance -= amount;
                            System.out.println("Withdrawal Successful");
                        } else {
                            System.out.println("Insufficient Balance");
                        }
                    }

                    else if (choice == 3)
                        break;
                }
                break;
            } else {
                System.out.println("Wrong PIN!");
            }
        }

    }
}

