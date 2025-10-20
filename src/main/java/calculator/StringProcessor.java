package calculator;

import java.util.ArrayList;
import java.util.List;

public class StringProcessor {
    private final Validator validator;
    private final Calculator calculator;

    public StringProcessor(Validator validator, Calculator calculator) {
        this.validator = validator;
        this.calculator = calculator;
    }

    public int process(String userInput) {
        validator.validateNull(userInput);
        if (userInput.isBlank()) {
            return 0;
        }
        String[] separated = separate(userInput);
        String[] numberParts = splitInput(separated[0], separated[1]);
        List<Integer> numbers = convert(numberParts);
        return calculator.total(numbers);
    }

    private List<Integer> convert(String[] numberParts) {
        List<Integer> numbers = new ArrayList<>();
        for (String part : numberParts) {
            numbers.add(parse(part));
        }
        return numbers;
    }

    private int parse(String part) {
        validator.validateNumber(part.trim());
        int n = Integer.parseInt(part.trim());
        validator.validatePositive(n);
        return n;
    }

    private String[] splitInput(String delimiterRegex, String numbersInput) {
        return numbersInput.split(delimiterRegex);
    }

    private String[] separate(String userInput) {
        if (userInput.startsWith("//")) {
            String[] separated = userInput.split("\\\\n", 2);
            String custom = processCustom(separated[0]);
            String tail = separated[1];
            String delimiterRegex = makeRegex(custom);
            return new String[]{delimiterRegex, tail};
        }
        return new String[]{makeRegex(), userInput};
    }

    private String makeRegex(String custom) {
        return "[,:" + custom + "]+";
    }

    private String makeRegex() {
        return "[,:]+";
    }

    private String processCustom(String customRaw) {
        String custom = customRaw.substring(2);
        validator.validateCustom(custom);
        return custom.replaceAll("[\\\\\\[\\]]", "\\\\$0");
    }
}
