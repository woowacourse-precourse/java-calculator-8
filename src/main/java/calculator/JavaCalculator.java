package calculator;

public class JavaCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        String[] numbers = input.split(",|:");
        int sum = 0;
        for (String numStr : numbers) {
            sum += Integer.parseInt(numStr);
        }
        return sum;
    }
}
