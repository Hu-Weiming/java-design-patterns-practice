package com.huweiming.patterns.command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Command pattern invoker - maintains command history for undo support.
 */
public class CommandHistory {

    private final Deque<Command> history = new ArrayDeque<>();

    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        Command command = history.pop();
        command.undo();
        return true;
    }

    public int size() {
        return history.size();
    }
}
