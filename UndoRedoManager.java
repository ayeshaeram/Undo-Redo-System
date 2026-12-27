import java.util.ArrayDeque;
import java.util.Deque;

public class UndoRedoManager {
    private TextDocument document = new TextDocument();
    private Deque<EditorAction> undoStack = new ArrayDeque<>();
    private Deque<EditorAction> redoStack = new ArrayDeque<>();

    public void insert(String value) {
        int position = document.length();
        document.insert(position, value);
        undoStack.push(new EditorAction("INSERT", position, "", value));
        redoStack.clear();
        System.out.println("Text inserted!");
    }

    public void deleteLast() {
        if (document.length() == 0) {
            System.out.println("Document is empty!");
            return;
        }

        int position = document.length() - 1;
        String oldText = document.getText().substring(position);
        document.delete(position, 1);
        undoStack.push(new EditorAction("DELETE", position, oldText, ""));
        redoStack.clear();
        System.out.println("Last character deleted!");
    }

    public void replace(String value) {
        String oldText = document.getText();
        document.replace(value);
        undoStack.push(new EditorAction("REPLACE", 0, oldText, value));
        redoStack.clear();
        System.out.println("Text replaced!");
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        EditorAction action = undoStack.pop();

        if (action.type.equals("INSERT")) {
            document.delete(action.position, action.newText.length());
        } else if (action.type.equals("DELETE")) {
            document.insert(action.position, action.oldText);
        } else if (action.type.equals("REPLACE")) {
            document.replace(action.oldText);
        }

        redoStack.push(action);
        System.out.println("Undo successful!");
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return;
        }

        EditorAction action = redoStack.pop();

        if (action.type.equals("INSERT")) {
            document.insert(action.position, action.newText);
        } else if (action.type.equals("DELETE")) {
            document.delete(action.position, action.oldText.length());
        } else if (action.type.equals("REPLACE")) {
            document.replace(action.newText);
        }

        undoStack.push(action);
        System.out.println("Redo successful!");
    }

    public void display() {
        System.out.println("\\nCurrent Document: " + document.getText());
        System.out.println("Undo Available: " + !undoStack.isEmpty());
        System.out.println("Redo Available: " + !redoStack.isEmpty());
    }
}
