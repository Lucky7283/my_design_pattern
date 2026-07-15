package com.coffeeshop;

import com.coffeeshop.facade.CoffeeShopFacade;
import com.coffeeshop.model.Coffee;
import com.coffeeshop.prototype.CloneableCoffee;
import com.coffeeshop.prototype.CoffeeOrder;
import com.coffeeshop.strategy.*;
import com.coffeeshop.template.CappuccinoPreparation;
import com.coffeeshop.template.EspressoPreparation;

/**
 * Main application demonstrating all design patterns in a coffee shop context.
 */
public class CoffeeShopApp {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   COFFEE SHOP - DESIGN PATTERNS DEMO");
        System.out.println("========================================\n");

        // Create the facade for simplified operations
        CoffeeShopFacade facade = new CoffeeShopFacade();

        // Register customers (Observer Pattern)
        System.out.println("--- Observer Pattern: Registering Customers ---");
        facade.registerCustomer("Alice");
        facade.registerCustomer("Bob");
        System.out.println();

        // Demonstrate Factory Method + Decorator + Strategy + Command + Facade
        System.out.println("--- Factory + Decorator + Strategy + Command + Facade ---");

        // Create coffee using Factory Method
        Coffee espresso = facade.createCoffee("espresso");
        System.out.println("Created: " + espresso.getDescription() + " ($" + espresso.getCost() + ")");

        // Add extras using Decorator Pattern
        Coffee espressoWithMilk = facade.addMilk(espresso);
        Coffee espressoWithMilkAndSugar = facade.addSugar(espressoWithMilk);
        System.out.println("Decorated: " + espressoWithMilkAndSugar.getDescription() + " ($" + espressoWithMilkAndSugar.getCost() + ")");

        // Apply VIP pricing strategy
        facade.setPricingStrategy(new VipPricingStrategy());
        int order1 = facade.placeOrder(espressoWithMilkAndSugar);
        facade.completeOrder(order1);
        System.out.println();

        // Another order with Loyalty strategy
        System.out.println("--- Another Order with Loyalty Strategy ---");
        facade.setPricingStrategy(new LoyaltyPricingStrategy());
        Coffee cappuccino = facade.createCoffee("cappuccino");
        Coffee cappuccinoWithExtras = facade.addExtras(cappuccino, true, true);
        int order2 = facade.placeOrder(cappuccinoWithExtras);
        facade.completeOrder(order2);
        System.out.println();

        // Student pricing
        System.out.println("--- Student Pricing ---");
        facade.setPricingStrategy(new StudentPricingStrategy());
        Coffee latte = facade.createCoffee("latte");
        int order3 = facade.placeOrder(latte);
        facade.completeOrder(order3);
        System.out.println();

        // Payment processing (Adapter Pattern)
        System.out.println("--- Adapter Pattern: Payment Processing ---");
        boolean paymentSuccess = facade.processPayment(5.00);
        System.out.println("Payment successful: " + paymentSuccess);
        System.out.println();

        // Prototype Pattern
        System.out.println("--- Prototype Pattern: Cloning Orders ---");
        CoffeeOrder originalOrder = new CoffeeOrder("Espresso with Milk", 3.00, "Alice");
        System.out.println("Original: " + originalOrder);
        CloneableCoffee clonedOrder = originalOrder.clone();
        System.out.println("Cloned: " + clonedOrder);
        System.out.println();

        // Template Method Pattern
        System.out.println("--- Template Method Pattern: Coffee Preparation ---");
        EspressoPreparation espressoPrep = new EspressoPreparation();
        espressoPrep.prepareCoffee();
        System.out.println();

        CappuccinoPreparation cappuccinoPrep = new CappuccinoPreparation();
        cappuccinoPrep.prepareCoffee();
        System.out.println();

        // Show order summary
        facade.showOrderSummary();

        System.out.println("========================================");
        System.out.println("   ALL PATTERNS DEMONSTRATED SUCCESSFULLY!");
        System.out.println("========================================");
    }
}
