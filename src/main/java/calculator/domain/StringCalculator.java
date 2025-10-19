package calculator.domain;

public class StringCalculator {
    private StringCalculator() {}

    public static int sum(String input) {
        Validator.validate(input);

        if (input.isEmpty()) {
            return 0;
        }

        String[] numbers = Parser.parse(input);
        int result = 0;

        for (String number : numbers) {
            int value = Integer.parseInt(number);
            result += value;
        }

        return result;
    }
}