package calculator;

public class StringCalculator {
    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = input.split(",|:");

        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number.trim());
        }

        return sum;
    }
}
