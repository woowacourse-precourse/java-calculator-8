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
            return input.substring(2, endIdx);
        }
        return null;
    }

    public List<Integer> getNumbers(String input, String delimiter) {
        if(delimiter == null) delimiter = "[,:]";
        String[] tokens = input.split(delimiter);
        validator.validateTokens(tokens);
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }
        return numbers;
    }
}
