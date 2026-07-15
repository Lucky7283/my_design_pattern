package com.coffeeshop;

import com.coffeeshop.facade.CoffeeShopFacade;
import com.coffeeshop.model.Coffee;
import com.coffeeshop.prototype.CoffeeOrder;
import com.coffeeshop.strategy.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CoffeeShopFacade facade = new CoffeeShopFacade();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("   WELCOME TO THE DESIGN PATTERN COFFEE SHOP  ");
        System.out.println("==============================================\n");

        try {
            System.out.print("Please enter your name: ");
            String name = scanner.nextLine();
            
            // Register customer to demonstrate Observer pattern
            facade.registerCustomer(name);

            System.out.print("Please enter type of coffee you want (Espresso, Cappuccino, Latte): ");
            String type = scanner.nextLine();

            // Validate type (Latte also exists in the project)
            while (!type.equalsIgnoreCase("espresso") && 
                   !type.equalsIgnoreCase("cappuccino") && 
                   !type.equalsIgnoreCase("latte")) {
                System.out.println("Invalid input! Please choose from our menu (Espresso, Cappuccino, Latte)");
                type = scanner.nextLine();
            }

            boolean wantMilk = false;
            boolean wantSugar = false;

            System.out.print("Do you want to add something to your coffee? (yes/no): ");
            String addExtra = scanner.nextLine();

            if (addExtra.equalsIgnoreCase("yes") || addExtra.equalsIgnoreCase("y")) {
                System.out.print("Do you want milk? (y/n): ");
                wantMilk = scanner.nextLine().equalsIgnoreCase("y");

                System.out.print("Do you want sugar? (y/n): ");
                wantSugar = scanner.nextLine().equalsIgnoreCase("y");
            }

            System.out.println("\nSelect your customer status:");
            System.out.println("1. Regular (No discount)");
            System.out.println("2. Loyal (10% discount)");
            System.out.println("3. VIP (20% discount)");
            System.out.print("Choice: ");

            String choice = scanner.nextLine();
            PricingStrategy strategy;
            switch (choice) {
                case "2":
                    strategy = new LoyaltyPricingStrategy();
                    break;
                case "3":
                    strategy = new VipPricingStrategy();
                    break;
                default:
                    strategy = new RegularPricingStrategy();
                    break;
            }

            System.out.println("\n--- Processing your order ---");
            
            // 1. Set pricing strategy in Facade
            facade.setPricingStrategy(strategy);
            
            // 2. Create coffee via Facade (Factory Method)
            Coffee coffee = facade.createCoffee(type);
            
            // 3. Add extras via Facade (Decorator)
            coffee = facade.addExtras(coffee, wantMilk, wantSugar);
            
            // 4. Place order (Command + Observer notification happens inside)
            int orderId = facade.placeOrder(coffee);
            
            // 5. Complete order to trigger final Observer notification
            System.out.println("Completing order #" + orderId + "...");
            facade.completeOrder(orderId);

            // Prototype demonstration: Cloning the order for records
            System.out.println("\n[System Info] Cloning the order for archive...");
            
            // Use the established Prototype implementation
            CoffeeOrder originalOrder = new CoffeeOrder(coffee, name);
            com.coffeeshop.prototype.CloneableCoffee archivedOrder = originalOrder.clone();
            
            System.out.println("[Archive] Original: " + originalOrder);
            System.out.println("[Archive] Saved copy: " + archivedOrder);

            System.out.println("\n--- Summary ---");
            facade.showOrderSummary();

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }

        System.out.println("\n==============================================");
        System.out.println("   THANK YOU FOR VISITING OUR PATTERN SHOP    ");
        System.out.println("==============================================");
    }
}
