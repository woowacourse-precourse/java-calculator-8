package calculator;

import config.InputValidator;

public class Calculation {

    public int sum(String[] tokens) {
        if (tokens == null || tokens.length == 0) return 0;
        int total = 0;
        for (int i = 0; i < tokens.length; i++) {
            InputValidator.validateNumberToken(tokens[i]);
            total += Integer.parseInt(tokens[i]);
        }
        return total;
    }
}
