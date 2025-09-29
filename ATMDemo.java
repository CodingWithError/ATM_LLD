package ATM;

import ATM.models.*;
import ATM.states.ATMContext;
import java.util.Scanner;

public class ATMDemo {
    private static ATMContext atm;
    private static Scanner scanner;
    private static ATMCard card1;
    private static ATMCard card2;
    
    public static void main(String[] args) {
        atm = new ATMContext();
        scanner = new Scanner(System.in);
        
        // Create sample cards
        card1 = new ATMCard("1111-2222-3333-4444", "1234567890");
        card2 = new ATMCard("5555-6666-7777-8888", "0987654321");
        
        System.out.println("=== Welcome to Simple ATM System ===\n");
        System.out.println("Available test cards:");
        System.out.println("Card 1: 1111-2222-3333-4444 (PIN: 1234, Balance: $5000)");
        System.out.println("Card 2: 5555-6666-7777-8888 (PIN: 4321, Balance: $3000)");
        
        boolean running = true;
        while (running) {
            System.out.println("\n=== ATM Status: " + atm.getCurrentStateName() + " ===");
            atm.getState().displayOptions();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            running = handleInput(choice);
        }
        
        scanner.close();
        System.out.println("Thank you for using the ATM Demo!");
    }

    private static boolean handleInput(String choice) {
        String state = atm.getCurrentStateName();
        switch (state) {
            case "Idle":
                switch (choice) {
                    case "1":
                        System.out.println("\nInserting Card 1...");
                        atm.insertCard(card1);
                        return true;
                    case "2":
                        System.out.println("\nInserting Card 2...");
                        atm.insertCard(card2);
                        return true;
                    case "0":
                        System.out.println("Exiting demo...");
                        return false;
                    default:
                        System.out.println("Invalid option. Please try again.");
                        return true;
                }
            case "Card Inserted":
                switch (choice) {
                    case "1":
                        System.out.print("Enter PIN: ");
                        String pin = scanner.nextLine();
                        atm.enterPin(pin);
                        return true;
                    case "2":
                        atm.cancelTransaction();
                        return true;
                    case "3":
                        atm.ejectCard();
                        return true;
                    case "0":
                        System.out.println("Exiting demo...");
                        return false;
                    default:
                        System.out.println("Invalid option. Please try again.");
                        return true;
                }
            case "PIN Validated":
                switch (choice) {
                    case "1":
                        atm.selectTransaction("balance");
                        return true;
                    case "2":
                        atm.selectTransaction("withdraw");
                        return true;
                    case "3":
                        atm.selectTransaction("deposit");
                        return true;
                    case "4":
                        atm.cancelTransaction();
                        return true;
                    case "5":
                        atm.ejectCard();
                        return true;
                    case "0":
                        System.out.println("Exiting demo...");
                        return false;
                    default:
                        System.out.println("Invalid option. Please try again.");
                        return true;
                }
            case "Transaction":
                switch (choice) {
                    case "1":
                        System.out.print("Enter amount: $");
                        try {
                            double amount = Double.parseDouble(scanner.nextLine());
                            atm.enterAmount(amount);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid amount format. Please enter a valid number.");
                        }
                        return true;
                    case "2":
                        atm.cancelTransaction();
                        return true;
                    case "0":
                        System.out.println("Exiting demo...");
                        return false;
                    default:
                        System.out.println("Invalid option. Please try again.");
                        return true;
                }
            default:
                return true;
        }
    }
}