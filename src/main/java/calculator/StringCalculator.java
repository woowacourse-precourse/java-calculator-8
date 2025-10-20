package calculator;

public class StringCalculator {
    private static final String DEFAULT_DELIMITER = ",|:";

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        String[] tokens = split(input, DEFAULT_DELIMITER);
        return sum(tokens);
    }

    private String[] split(String input, String delimiter) {
        return input.split(delimiter);
    }

    private int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                result += Integer.parseInt(number); // 음수/비숫자 검증은 이후 단계
            }
        }
        return result;
    }
}