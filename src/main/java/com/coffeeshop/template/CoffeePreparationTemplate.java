package com.coffeeshop.template;

import com.coffeeshop.model.Coffee;

/**
 * Template Method Pattern: Defines the template for preparing coffee.
 */
public abstract class CoffeePreparationTemplate implements Coffee {

    /**
     * Template method defining the coffee preparation algorithm.
     */
    public final void prepareCoffee() {
        boilWater();
        brewCoffee();
        pourInCup();
        addCondiments();
        serve();
    }

    protected void boilWater() {
        System.out.println("Boiling water...");
    }

    protected abstract void brewCoffee();

    protected void pourInCup() {
        System.out.println("Pouring into cup...");
    }

    protected abstract void addCondiments();

    protected void serve() {
        System.out.println("Serving " + getDescription());
    }

    @Override
    public abstract String getDescription();

    @Override
    public abstract double getCost();
}
