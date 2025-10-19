package calculator.domain;

import static calculator.exception.CustomInputExceptionMessage.OPERAND_NEGATIVE_NUMBER;
import static calculator.exception.CustomInputExceptionMessage.OPERAND_NOT_NUMBER;

public class Operand {
    private final int value;

    public Operand(String value) {
        this.value = parseInt(value);
        validatePositiveNumber();
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(OPERAND_NOT_NUMBER.getMessage());
        }
    }

    private void validatePositiveNumber() {
        if (value < 0) {
            throw new IllegalArgumentException(OPERAND_NEGATIVE_NUMBER.getMessage());
        }
    }

    public int getValue() {
        return value;
    }
}