package com.coffeeshop.facade;

import com.coffeeshop.adapter.ExternalPaymentGateway;
import com.coffeeshop.adapter.PaymentAdapter;
import com.coffeeshop.adapter.PaymentService;
import com.coffeeshop.command.OrderCommand;
import com.coffeeshop.command.OrderInvoker;
import com.coffeeshop.command.ProcessOrderCommand;
import com.coffeeshop.decorator.CoffeeDecorator;
import com.coffeeshop.decorator.MilkDecorator;
import com.coffeeshop.decorator.SugarDecorator;
import com.coffeeshop.factory.CoffeeFactory;
import com.coffeeshop.factory.EspressoFactory;
import com.coffeeshop.factory.CappuccinoFactory;
import com.coffeeshop.factory.LatteFactory;
import com.coffeeshop.model.Coffee;
import com.coffeeshop.observer.Customer;
import com.coffeeshop.observer.OrderObserver;
import com.coffeeshop.singleton.CoffeeShop;
import com.coffeeshop.strategy.PricingStrategy;
import com.coffeeshop.strategy.RegularPricingStrategy;

/**
 * Facade Pattern: Simplifies complex coffee shop operations.
 * Provides a unified interface to the subsystem.
 */
public class CoffeeShopFacade {
    private final CoffeeShop coffeeShop;
    private final OrderInvoker orderInvoker;
    private PricingStrategy pricingStrategy;

    public CoffeeShopFacade() {
        this.coffeeShop = CoffeeShop.getInstance();
        this.orderInvoker = new OrderInvoker();
        this.pricingStrategy = new RegularPricingStrategy();
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public void registerCustomer(String customerName) {
        OrderObserver customer = new Customer(customerName);
        coffeeShop.addObserver(customer);
    }

    public Coffee createCoffee(String type) {
        CoffeeFactory factory;
        switch (type.toLowerCase()) {
            case "espresso":
                factory = new EspressoFactory();
                break;
            case "cappuccino":
                factory = new CappuccinoFactory();
                break;
            case "latte":
                factory = new LatteFactory();
                break;
            default:
                throw new IllegalArgumentException("Unknown coffee type: " + type);
        }
        return factory.createCoffee();
    }

    public Coffee addMilk(Coffee coffee) {
        return new MilkDecorator(coffee);
    }

    public Coffee addSugar(Coffee coffee) {
        return new SugarDecorator(coffee);
    }

    public Coffee addExtras(Coffee coffee, boolean milk, boolean sugar) {
        Coffee result = coffee;
        if (milk) {
            result = new MilkDecorator(result);
        }
        if (sugar) {
            result = new SugarDecorator(result);
        }
        return result;
    }

    public double calculatePrice(Coffee coffee) {
        return pricingStrategy.calculatePrice(coffee.getCost());
    }

    public int placeOrder(Coffee coffee) {
        double finalPrice = calculatePrice(coffee);
        System.out.println("Final price (" + pricingStrategy.getDescription() + "): $" + String.format("%.2f", finalPrice));

        OrderCommand command = new ProcessOrderCommand(coffeeShop, coffee);
        orderInvoker.executeCommand(command);
        return command instanceof ProcessOrderCommand ? ((ProcessOrderCommand) command).getOrderId() : -1;
    }

    public void completeOrder(int orderId) {
        coffeeShop.completeOrder(orderId);
    }

    public boolean processPayment(double amount) {
        ExternalPaymentGateway externalGateway = new ExternalPaymentGateway();
        PaymentService paymentService = new PaymentAdapter(externalGateway);
        return paymentService.processPayment(amount);
    }

    public void showOrderSummary() {
        System.out.println("\n=== Order Summary ===");
        for (Coffee coffee : coffeeShop.getOrders()) {
            System.out.println("- " + coffee.getDescription() + ": $" + String.format("%.2f", coffee.getCost()));
        }
        System.out.println("=====================\n");
    }
}
