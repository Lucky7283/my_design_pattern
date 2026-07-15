package com.coffeeshop.template;

/**
 * Concrete Template: Espresso preparation.
 */
public class EspressoPreparation extends CoffeePreparationTemplate {
    @Override
    protected void brewCoffee() {
        System.out.println("Brewing espresso under high pressure...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("No condiments for pure espresso.");
    }

    @Override
    public String getDescription() {
        return "Espresso (Template Method)";
    }

    @Override
    public double getCost() {
        return 2.50;
    }
}
