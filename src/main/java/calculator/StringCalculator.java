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

        if (input.startsWith("//")) {
            return calculateWithCustomDelimiter(input);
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

    private int calculateWithCustomDelimiter(String input) {
        int endIndex = input.indexOf("\n");
        String customDelimiter = input.substring(2, endIndex);
        String num = input.substring(endIndex + 1);

        String[] numbers = num.split(customDelimiter);
        return sum(numbers);
    }
}
