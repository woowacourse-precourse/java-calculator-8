package calculator;

public class InputParser {

    private static final char[] DELIMITERS = {',', ':'};

    public static int[] parseToInt(String input) {
        String[] tokens = input.split(makeRegex());
        int[] result = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            result[i] = Integer.parseInt(tokens[i]);
        }
        return result;
    }

    private static String makeRegex() {
        StringBuilder regex = new StringBuilder();
        regex.append('[');
        for (char delimiter : DELIMITERS) {
            regex.append(delimiter);
        }
        regex.append(']');
        return regex.toString();
    }
}
