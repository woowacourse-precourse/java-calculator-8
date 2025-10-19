package calculator.parsing;

public class RegexFactory {
    private static final String defaultRegex = ",|:";

    public static RegexRecord getDefaultRegex() {
        return new RegexRecord(defaultRegex);
    }

    public static RegexRecord getCustomRegex(String raw) {
        return new RegexRecord(raw);
    }
}
