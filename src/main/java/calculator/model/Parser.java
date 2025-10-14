package calculator.model;

public class Parser {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    public int[] parse(String input) {
        String delimiters = DEFAULT_DELIMITERS;

        return extractNumbers(input, delimiters);
    }

    private int[] extractNumbers(String num, String delimiters) {
        String[] parts = num.split(delimiters);
        int[] numbers = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        return numbers;
    }
}
