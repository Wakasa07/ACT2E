/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marvin
 */
import java.util.Scanner;
public class cafeteria {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

        System.out.println("=== Coffee Shop Menu ===");
        System.out.println("1. Espresso: 50php");
        System.out.println("2. Cappuccino: 70php");
        System.out.println("3. Latte: 65php");
        System.out.println("4. Americano: 60php");

        int choice = 0;
        boolean validMenu = false;
        while (!validMenu) {
            System.out.print("Enter your choice (1-4): ");
            if (input.hasNextInt()) {
                choice = input.nextInt();
                if (choice >= 1 && choice <= 4) {
                    validMenu = true;
                } else {
                    System.out.println("Invalid choice! Please select 1 - 4 only.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number (1-4).");
                input.next();
            }
        }

        // Prices
        int price = 0;
        String coffeeName = "";
        switch (choice) {
            case 1 -> {
                price = 50;
                coffeeName = "Espresso";
            }
            case 2 -> {
                price = 70;
                coffeeName = "Cappuccino";
            }
            case 3 -> {
                price = 65;
                coffeeName = "Latte";
            }
            case 4 -> {
                price = 60;
                coffeeName = "Americano";
            }
        }

        System.out.println("You ordered: " + coffeeName + " - " + price + " php each");

        int qty = 0;
        boolean validQty = false;
        while (!validQty) {
            System.out.print("How many " + coffeeName + " would you like to order? ");
            if (input.hasNextInt()) {
                qty = input.nextInt();
                if (qty > 0) {
                    validQty = true;
                } else {
                    System.out.println("Quantity must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }
        }

        int mealTotal = price * qty;

        // Ask for Senior/PWD
        boolean isDiscounted = false;
        boolean validDiscount = false;
        while (!validDiscount) {
            System.out.print("Are you a Senior Citizen or PWD? (1.Yes  2.No): ");
            if (input.hasNextInt()) {
                int discountChoice = input.nextInt();
                if (discountChoice == 1) {
                    isDiscounted = true;
                    validDiscount = true;
                } else if (discountChoice == 2) {
                    isDiscounted = false;
                    validDiscount = true;
                } else {
                    System.out.println("Invalid choice! Please enter 1 or 2.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }
        }

        double discount = 0;
        if (isDiscounted) {
            discount = mealTotal * 0.10;
            System.out.println("You received a 10% discount as Senior/PWD.");
        }

        double mealAfterDiscount = mealTotal - discount;

        // Bread Option
        System.out.println("Would you like to add bread?\n1. Yes\n2. No");
        int breadChoice = 0;
        boolean validBreadChoice = false;
        while (!validBreadChoice) {
            if (input.hasNextInt()) {
                breadChoice = input.nextInt();
                if (breadChoice == 1 || breadChoice == 2) {
                    validBreadChoice = true;
                } else {
                    System.out.println("Invalid choice! Please enter 1 or 2.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }
        }

        int breadTotal = 0;
        String breadName = "";
        if (breadChoice == 1) {
            // Show bread menu
            System.out.println("Choose a bread type:");
            System.out.println("1. Croissant - 30php");
            System.out.println("2. Banana Bread - 25php");
            System.out.println("3. Cheese Roll - 20php");

            int breadType = 0;
            boolean validBreadType = false;
            while (!validBreadType) {
                System.out.print("Enter your choice (1-3): ");
                if (input.hasNextInt()) {
                    breadType = input.nextInt();
                    if (breadType >= 1 && breadType <= 3) {
                        validBreadType = true;
                    } else {
                        System.out.println("Invalid choice! Choose 1 to 3.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    input.next();
                }
            }

            int breadPrice = 0;
            switch (breadType) {
                case 1 -> {
                    breadName = "Croissant";
                    breadPrice = 30;
                }
                case 2 -> {
                    breadName = "Banana Bread";
                    breadPrice = 25;
                }
                case 3 -> {
                    breadName = "Cheese Roll";
                    breadPrice = 20;
                }
            }

            int breadQty = 0;
            boolean validBreadQty = false;
            while (!validBreadQty) {
                System.out.print("How many " + breadName + " would you like? ");
                if (input.hasNextInt()) {
                    breadQty = input.nextInt();
                    if (breadQty > 0) {
                        validBreadQty = true;
                        breadTotal = breadPrice * breadQty;
                    } else {
                        System.out.println("Quantity must be greater than 0.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    input.next();
                }
            }
        }

        double subtotal = mealAfterDiscount + breadTotal;
        double vat = subtotal * 0.12;
        double total = subtotal + vat;

        System.out.println("\n======= ORDER SUMMARY ==========");
        System.out.println("Coffee Total : " + mealTotal + " php");
        System.out.println("Discount : " + discount + " php");
        System.out.println("Coffee After Discount: " + mealAfterDiscount + " php");
        System.out.println("Bread Total : " + breadTotal + " php");
        System.out.println("Subtotal : " + subtotal + " php");
        System.out.println("VAT (12%) : " + vat + " php");
        System.out.println("-------------------------------");
        System.out.println("TOTAL TO PAY : " + total + " php");
        System.out.println("======= PLEASE PAY ==========");

        double cash = 0;
        boolean validCash = false;
        while (!validCash) {
            System.out.print("Enter your cash: ");
            if (input.hasNextDouble()) {
                cash = input.nextDouble();
                if (cash >= total) {
                    validCash = true;
                } else {
                    System.out.println("Not enough cash. Please enter again.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid amount.");
                input.next();
            }
        }

        double change = cash - total;

        System.out.println("\n======= FINAL RECEIPT ==========");
        System.out.println("Coffee Total : " + mealTotal + " php");
        System.out.println("Discount : " + discount + " php");
        System.out.println("Coffee After Discount: " + mealAfterDiscount + " php");
        System.out.println("Bread Total : " + breadTotal + " php");
        System.out.println("Subtotal : " + subtotal + " php");
        System.out.println("VAT (12%) : " + vat + " php");
        System.out.println("-------------------------------");
        System.out.println("TOTAL TO PAY : " + total + " php");
        System.out.println("Cash Given : " + cash + " php");
        System.out.println("Change : " + change + " php");
        System.out.println("======= THANK YOU! ===========");
    }
}
