package     org.example;

public class TextUtils {

    public int length(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        return text.length();
    }

    public String toUpper(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        return text.toUpperCase();
    }

    public String toLower(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        return text.toLowerCase();
    }

    public boolean isEmpty(String text) {
        return text == null || text.isEmpty();
    }
}
