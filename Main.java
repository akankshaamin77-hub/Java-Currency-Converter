
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CurrencyConverter converter = new CurrencyConverter();

        int choice;
        double amount, result;

        do {
            System.out.println("\n================================");
            System.out.println("       CURRENCY CONVERTER");
            System.out.println("================================");
            System.out.println("1. INR to USD");
            System.out.println("2. USD to INR");
            System.out.println("3. INR to EUR");
            System.out.println("4. EUR to INR");
            System.out.println("5. INR to GBP");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {

                System.out.print("Enter amount: ");
                amount = sc.nextDouble();

                if (amount < 0) {
                    System.out.println("Please enter a valid amount.");
                    continue;
                }

                switch (choice) {

                    case 1:
                        result = converter.inrToUsd(amount);
                        System.out.printf("Converted Amount: USD %.2f%n", result);
                        break;

                    case 2:
                        result = converter.usdToInr(amount);
                        System.out.printf("Converted Amount: INR %.2f%n", result);
                        break;

                    case 3:
                        result = converter.inrToEur(amount);
                        System.out.printf("Converted Amount: EUR %.2f%n", result);
                        break;

                    case 4:
                        result = converter.eurToInr(amount);
                        System.out.printf("Converted Amount: INR %.2f%n", result);
                        break;

                    case 5:
                        result = converter.inrToGbp(amount);
                        System.out.printf("Converted Amount: GBP %.2f%n", result);
                        break;
                }

            } else if (choice == 6) {
                System.out.println("Thank you for using Currency Converter!");

            } else {
                System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
