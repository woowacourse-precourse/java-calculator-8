package calculator;

public class StringAddCalculator {
    public int calculate(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }

        return 0;
    }

    private boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }
}
