package calculator;

import java.util.ArrayList;
import java.util.List;

public class Separator {

    private final Validator validator;

    public Separator(Validator validator) {
        this.validator = validator;
    }

    public String getCustomDelimiter(String input) {
        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            validator.validateCustomDelimiterFormat(endIdx);
            String delimiter = input.substring(2, endIdx);
            validator.validateCustomDelimiter(delimiter);
            return delimiter;
        }
        return null;
    }

    public List<Integer> getNumbers(String input, String delimiter) {
        if(delimiter == null) {
            delimiter = "[,:]";
        } else {
            int idxAfterDelimiter = input.indexOf("\\n") + 2;
            input = input.substring(idxAfterDelimiter);
        }

        String[] tokens = input.split(delimiter);
        validator.validateTokens(tokens);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int num = Integer.parseInt(token);
            validator.validateNumber(num);
            numbers.add(num);
        }
        return numbers;
    }
}
