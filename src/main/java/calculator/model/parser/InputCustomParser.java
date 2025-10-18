package calculator.model.parser;


public class InputCustomParser {
    private final String customSeparator;
    private final String content;

    public InputCustomParser(String input) {
        String[] parse = input.split("\n");
        this.customSeparator = parse[0].substring(2);
        this.content = parse[1].trim();
    }

    public String getCustomSeparator() {
        return customSeparator;
    }

    public String getContent() {
        return content;
    }
}
