package calculator.model;

import static calculator.model.Calculator.PREFIX;
import static calculator.model.Calculator.SUFFIX;


public class Validator {

    public void validateCustomDelimiter(String input) {
        if (input.contains(PREFIX) && input.contains(SUFFIX)) {
            return;
        }
        if (!input.contains(PREFIX) && !input.contains(SUFFIX)) return;
        throw new IllegalArgumentException();
    }

    public void validatePositiveNumber(String[] splits) {
        for (String s : splits) {
            if (s.isEmpty()) continue;
            try {
                int num = Integer.parseInt(s);
                if (num <= 0) throw new IllegalArgumentException();
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
    }
}
