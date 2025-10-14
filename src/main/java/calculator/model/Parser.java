package calculator.model;

public class Parser {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    public int[] parse(String input) {
        // 빈 문자열("")을 입력받으면 0을 반환
        if (input.isEmpty()) {
            return new int[0];
        }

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
