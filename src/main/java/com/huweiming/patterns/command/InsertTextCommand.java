package com.huweiming.patterns.command;

public class InsertTextCommand implements Command {

    private final TextEditor editor;
    private final String text;

    public InsertTextCommand(TextEditor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void execute() {
        editor.insertText(text);
    }

    @Override
    public void undo() {
        editor.deleteText(text.length());
    }
}
