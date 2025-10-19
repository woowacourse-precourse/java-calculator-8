package calculator;

public class StringParser {
    public static String[] split(String input) {
        if (input.startsWith("//")) {
            int endIndex = input.indexOf("\\n");
            String delimiter = input.substring(2, endIndex);
            input = input.substring(endIndex + 2);
            return input.split(delimiter);
        }
        return input.split("[,:]");
    }
}
