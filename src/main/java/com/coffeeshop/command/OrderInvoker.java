package com.coffeeshop.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Command Invoker: Manages and executes order commands.
 */
public class OrderInvoker {
    private final List<OrderCommand> commandHistory;

    public OrderInvoker() {
        this.commandHistory = new ArrayList<>();
    }

    public void executeCommand(OrderCommand command) {
        command.execute();
        commandHistory.add(command);
    }

    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            OrderCommand lastCommand = commandHistory.remove(commandHistory.size() - 1);
            lastCommand.undo();
        }
    }

    public List<OrderCommand> getCommandHistory() {
        return new ArrayList<>(commandHistory);
    }
}
