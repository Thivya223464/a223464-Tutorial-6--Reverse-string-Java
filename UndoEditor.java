import java.util.Stack;

public class UndoEditor {
    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    // Returns the removed word, or null if there is nothing to remove
    public String undo() {
        if (textStack.isEmpty()) return null;
        String word = textStack.pop();
        undoStack.push(word);
        return word;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack)); // oldest undo first
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack)); // first word first
    }
}
