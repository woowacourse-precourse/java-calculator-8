package calculator.delimiter;

import static calculator.constant.ErrorMessage.INVALID_DELIMITER_LENGTH;

public class Delimiter {

    private final String delimiter;

    public Delimiter(String delimiter) {
        validate(delimiter);
        this.delimiter = delimiter;
    }

    private void validate(String delimiter) {
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException(INVALID_DELIMITER_LENGTH);
        }
    }
}