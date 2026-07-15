package com.coffeeshop.command;

import com.coffeeshop.model.Coffee;
import com.coffeeshop.singleton.CoffeeShop;

/**
 * Concrete Command: Processes a coffee order.
 */
public class ProcessOrderCommand implements OrderCommand {
    private final CoffeeShop coffeeShop;
    private final Coffee coffee;
    private int orderId;
    private boolean executed;

    public ProcessOrderCommand(CoffeeShop coffeeShop, Coffee coffee) {
        this.coffeeShop = coffeeShop;
        this.coffee = coffee;
        this.executed = false;
    }

    @Override
    public void execute() {
        if (!executed) {
            orderId = coffeeShop.placeOrder(coffee);
            executed = true;
            System.out.println("Command: Order processed with ID " + orderId);
        }
    }

    @Override
    public void undo() {
        if (executed) {
            System.out.println("Command: Undoing order #" + orderId);
            executed = false;
        }
    }

    public int getOrderId() {
        return orderId;
    }
}
