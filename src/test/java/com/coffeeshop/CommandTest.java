package com.coffeeshop;

import com.coffeeshop.command.OrderCommand;
import com.coffeeshop.command.OrderInvoker;
import com.coffeeshop.command.ProcessOrderCommand;
import com.coffeeshop.factory.CappuccinoFactory;
import com.coffeeshop.model.Coffee;
import com.coffeeshop.singleton.CoffeeShop;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Command Pattern.
 */
public class CommandTest {

    private CoffeeShop coffeeShop;

    @BeforeEach
    void setUp() {
        coffeeShop = CoffeeShop.getInstance();
        coffeeShop.reset();
    }

    @Test
    void testProcessOrderCommand() {
        Coffee coffee = new CappuccinoFactory().createCoffee();
        ProcessOrderCommand command = new ProcessOrderCommand(coffeeShop, coffee);

        command.execute();
        assertTrue(command.getOrderId() > 0);
    }

    @Test
    void testOrderInvoker() {
        OrderInvoker invoker = new OrderInvoker();
        Coffee coffee = new CappuccinoFactory().createCoffee();
        OrderCommand command = new ProcessOrderCommand(coffeeShop, coffee);

        invoker.executeCommand(command);
        assertEquals(1, invoker.getCommandHistory().size());

        invoker.undoLastCommand();
        assertEquals(0, invoker.getCommandHistory().size());
    }
}
