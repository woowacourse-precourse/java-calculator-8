package calculator.service;

import calculator.parser.DelimiterParser;
import java.util.List;

public class StringCalculator {

    private final DelimiterParser parser = new DelimiterParser();

    public int add(String input) {

        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        List<String> tokens = parser.splitAllowMixing(input);
        int sum = 0;
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            sum += Integer.parseInt(token.trim());
        }
        return sum;
    }
}
