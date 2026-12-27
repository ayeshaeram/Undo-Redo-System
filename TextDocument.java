public class TextDocument {
    private StringBuilder text = new StringBuilder();

    public String getText() {
        return text.toString();
    }

    public int length() {
        return text.length();
    }

    public void insert(int position, String value) {
        text.insert(position, value);
    }

    public void delete(int position, int length) {
        text.delete(position, position + length);
    }

    public void replace(String value) {
        text.setLength(0);
        text.append(value);
    }
}
