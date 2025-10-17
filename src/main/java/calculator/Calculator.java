package calculator;

public class Calculator {
    public static int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        return Integer.parseInt(input);
    }
}
