package calculator;

public class WhitespaceRemover {
    public static String removeWhitespaces(String input) {
        return input.replaceAll("\\s+", "");
    }
}
