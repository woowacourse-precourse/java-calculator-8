package calculator;

public class Calculator {
    
    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = input;

        String[] parts = numbers.split(delimiter);
        int sum = 0;

        for (String part : parts) {
            int num = Integer.parseInt(part);
            sum += num;
        }

        return sum;
    }
}
