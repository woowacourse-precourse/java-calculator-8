package calculator;

public class DelimiterParser {

    public boolean hasCustomDelimiter(String input) {
        return input.startsWith("//");
    }

    public String extractCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf("\n");
        return input.substring(2, delimiterEndIndex);
    }

    public String extractNumbers(String input) {
        int delimiterEndIndex = input.indexOf("\n");
        return input.substring(delimiterEndIndex + 1);
    }

    public String[] splitByDefaultDelimiters(String input) {
        return input.split("[,:]");
    }

    public String[] splitByCustomDelimiter(String input, String delimiter) {
        return input.split(delimiter);
    }
}