package com.coffeeshop.template;

/**
 * Concrete Template: Cappuccino preparation.
 */
public class CappuccinoPreparation extends CoffeePreparationTemplate {
    @Override
    protected void brewCoffee() {
        System.out.println("Brewing espresso shot...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding steamed milk and milk foam...");
    }

    @Override
    public String getDescription() {
        return "Cappuccino (Template Method)";
    }

    @Override
    public double getCost() {
        return 3.50;
    }
}
