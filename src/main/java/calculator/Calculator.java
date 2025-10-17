package calculator;

public class Calculator {
    public static int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        int result = 0;
        String[] numbers = input.split("[,:]");
        for (String numStr : numbers) {
            result += Integer.parseInt(numStr);
        }
        return result;
    }
}
