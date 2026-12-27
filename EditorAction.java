public class EditorAction {
    String type;
    int position;
    String oldText;
    String newText;

    public EditorAction(String type, int position, String oldText, String newText) {
        this.type = type;
        this.position = position;
        this.oldText = oldText;
        this.newText = newText;
    }
}
