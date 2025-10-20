package calculator;

public class StringCalculator {

    public int calculate(String input) {

        if (input.isEmpty()) {
            return 0;
        }

        if (input.contains(",") || input.contains(":")) {
            String[] numbers = input.split("[,:]");
            return sum(numbers);
        }

        return Integer.parseInt(input);
    }

    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            total += Integer.parseInt(number);
        }
        return total;
    }
}
