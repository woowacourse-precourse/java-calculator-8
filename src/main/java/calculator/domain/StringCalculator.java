package calculator.domain;

import calculator.util.Validator;

public class StringCalculator {

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        Parser parser = new Parser(input);
        String[] tokens = parser.parse();

        int sum = 0;
        for (String token : tokens) {
            int number = Validator.parsePositiveNumber(token);
            sum += number;
        }
        return sum;
    }
}