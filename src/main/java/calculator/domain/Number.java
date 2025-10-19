package calculator.domain;

import static calculator.utils.ErrorMessage.*;

public class Number {
    private final int number;

    public Number(int number) {
        numberValidate(number);
        this.number = number;
    }

    public static Number from(String textNumber) {
        if (textNumber == null || textNumber.isEmpty()) {
            return new Number(0);
        }

        if (textNumber.isBlank()) {
            throw new IllegalArgumentException(CONTAINS_WHITESPACE);
        }

        try {
            return new Number(Integer.parseInt(textNumber));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER);
        }

    }

    public int getNumber() {
        return number;
    }

    private static void numberValidate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(NEGATIVE_NUMBER);
        }
    }


}
