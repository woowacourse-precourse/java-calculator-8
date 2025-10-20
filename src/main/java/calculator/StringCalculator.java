package calculator;

import java.util.List;

public class StringCalculator {

    private final InputParser parser = new InputParser();

    public int add(String input) {

        List<String> tokens = parser.parseTokens(input);
        int sum = 0;

        for (String token : tokens) {
            int n = Integer.parseInt(token);
            sum += n;
        }
        return sum;
    }

}
