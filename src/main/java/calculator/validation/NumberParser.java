package calculator.validation;

public class NumberParser {
    private final NumberValidator validator;

    public NumberParser(NumberValidator validator) {
        this.validator = validator;
    }

    public int parse(String numberString) {
        validator.validate(numberString);
        return safelyParse(numberString.trim());
    }

    private int safelyParse(String numberString) {
        try {
            int number = Integer.parseInt(numberString);
            validator.validate(number);
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + numberString, e);
        }
    }

}