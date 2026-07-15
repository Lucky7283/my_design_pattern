package com.coffeeshop.command;

/**
 * Command Pattern: Interface for order commands.
 */
public interface OrderCommand {
    void execute();
    void undo();
}
