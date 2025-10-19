package calculator;

public class DelimiterResult {
    private final String text;
    private final String delimiter;
    private final boolean custom;

    public DelimiterResult(String text, String delimiter, boolean custom) {
        this.text = text;
        this.delimiter = delimiter;
        this.custom = custom;
    }

    public String getText() {
        return text;
    }
    public String getDelimiter() {
        return delimiter;
    }
    public boolean isCustom() {
        return custom;
    }
}