package calculator;

public class InputParser {

    public static int[] parseToInt(String input) {

        String[] tokens = input.split(",");
        int[] result = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            result[i] = Integer.parseInt(tokens[i]);
        }
        return result;

    }
}
