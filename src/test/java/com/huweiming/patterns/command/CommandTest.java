package com.huweiming.patterns.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {

    @Test
    void shouldExecuteAndUndoCommands() {
        TextEditor editor = new TextEditor();
        CommandHistory history = new CommandHistory();

        history.executeCommand(new InsertTextCommand(editor, "Hello"));
        assertEquals("Hello", editor.getContent());

        history.executeCommand(new InsertTextCommand(editor, " World"));
        assertEquals("Hello World", editor.getContent());

        history.undo();
        assertEquals("Hello", editor.getContent());

        history.undo();
        assertEquals("", editor.getContent());
    }

    @Test
    void undoOnEmptyHistoryShouldReturnFalse() {
        CommandHistory history = new CommandHistory();
        assertFalse(history.undo());
    }
}
