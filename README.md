# Coffee Shop Design Patterns

[![Java](https://img.shields.io/badge/Java-17%2B-blue)](https://www.oracle.com/java/)
[![Build Tool](https://img.shields.io/badge/Build%20Tool-Maven-red)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Unlicensed-lightgrey)](https://choosealicense.com/no-permission/)

## Overview

This repository demonstrates core GoF design patterns within a coffee shop domain. The implementation uses a simplified order workflow, where coffee objects are created, decorated with condiments, priced by customer type, processed through commands, and finalized with notifications.

Key pattern themes:
- **Factory Method** creates coffee beans for `Espresso`, `Cappuccino`, and `Latte`.
- **Decorator** wraps base beverages with condiments such as `Milk` and `Sugar` without changing the original coffee classes.
- **Strategy** applies pricing rules dynamically for `Regular`, `Loyal`, and `VIP` customers.
- **Observer** notifies registered customers when an order is ready.
- **Facade** hides subsystem complexity behind a single `CoffeeShopFacade` interface.

## Pattern Comparison Table

| Pattern Name | Pattern Type | Coffee Shop Use Case |
|-------------|---------------|-----------------------|
| Factory Method | Creational | Create coffee variants (`Espresso`, `Cappuccino`, `Latte`) with `CoffeeFactory` implementations |
| Prototype | Creational | Clone `CoffeeOrder` objects for repeated orders or archival copies |
| Singleton | Creational | Maintain a single `CoffeeShop` order manager and observer registry |
| Decorator | Structural | Add `Milk`, `Sugar`, or `Whipped Cream` to a base coffee dynamically |
| Facade | Structural | Simplify subsystem access through `CoffeeShopFacade` |
| Adapter | Structural | Adapt third-party `ExternalPaymentGateway` to internal `PaymentService` |
| Strategy | Behavioral | Apply price variations for `Regular`, `Loyalty`, `Student`, and `VIP` customers |
| Observer | Behavioral | Notify `Customer` observers when an order status changes |
| Command | Behavioral | Encapsulate order processing with `ProcessOrderCommand` and `OrderInvoker` |
| Template Method | Behavioral | Standardize coffee preparation steps for `EspressoPreparation` and `CappuccinoPreparation` |

## Project Directory Structure

```
src/main/java/com/coffeeshop/
├── adapter/
│   ├── ExternalPaymentGateway.java
│   ├── PaymentAdapter.java
│   └── PaymentService.java
├── command/
│   ├── OrderCommand.java
│   ├── OrderInvoker.java
│   └── ProcessOrderCommand.java
├── decorator/
│   ├── CoffeeDecorator.java
│   ├── MilkDecorator.java
│   ├── SugarDecorator.java
│   └── WhippedCreamDecorator.java
├── facade/
│   └── CoffeeShopFacade.java
├── factory/
│   ├── CappuccinoFactory.java
│   ├── CoffeeFactory.java
│   ├── EspressoFactory.java
│   └── LatteFactory.java
├── model/
│   └── Coffee.java
├── observer/
│   ├── Customer.java
│   ├── OrderObserver.java
│   └── OrderSubject.java
├── prototype/
│   ├── CloneableCoffee.java
│   └── CoffeeOrder.java
├── singleton/
│   └── CoffeeShop.java
├── strategy/
│   ├── LoyaltyPricingStrategy.java
│   ├── PricingStrategy.java
│   ├── RegularPricingStrategy.java
│   ├── StudentPricingStrategy.java
│   └── VipPricingStrategy.java
├── template/
│   ├── CappuccinoPreparation.java
│   ├── CoffeePreparationTemplate.java
│   └── EspressoPreparation.java
├── CoffeeShopApp.java
└── Main.java
```

## Execution Guide

### Clone repository

```bash
git clone https://github.com/Lucky7283/my_design_pattern.git
cd my_design_pattern
```

### Build with Maven

```bash
mvn clean package
```

### Run with Maven / Java

```bash
java -cp target/classes com.coffeeshop.CoffeeShopApp
```

### Build and run with javac

```bash
mkdir -p out
javac -d out src/main/java/com/coffeeshop/*.java src/main/java/com/coffeeshop/*/*.java
java -cp out com.coffeeshop.CoffeeShopApp
```

### Run unit tests

```bash
mvn test
```

## Sample Console Output

```text
========================================
   COFFEE SHOP - DESIGN PATTERNS DEMO
========================================

--- Observer Pattern: Registering Customers ---

--- Factory + Decorator + Strategy + Command + Facade ---
Created: Espresso ($2.50)
Decorated: Espresso, Milk, Sugar ($3.20)
Final price (VIP discount): $2.56
Order #1 placed: Espresso, Milk, Sugar
Command: Order processed with ID 1
[Customer Alice] Notification: Order #1 is ready!

--- Adapter Pattern: Payment Processing ---
External Gateway: Processing payment of 500.0 cents
Payment successful: true

=== Order Summary ===
- Espresso, Milk, Sugar: $3.20
=====================
```

## Why this project matters

This repository is a clean, recruiter-friendly demonstration of how design patterns can be composed in a single domain. It showcases the separation of concerns between object creation, runtime behavior, structural composition, and workflow orchestration in a Java application.
