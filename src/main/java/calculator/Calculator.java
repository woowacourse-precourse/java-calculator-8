package calculator;


public class Calculator {

    private final StringValidator validator;
    private final StringFilter filter;

    public Calculator(StringValidator validator, StringFilter filter) {
        this.validator = validator;
        this.filter = filter;
    }

    public int add(String text) {

        String[] numberStrings = filter.split(text);

        if (numberStrings.length == 0) {
            return 0;
        }

        int sum = 0;
        for (String numStr : numberStrings) {

            int number = validator.validateAndParseInt(numStr);

            sum += number;
        }

        return sum;
    }
}