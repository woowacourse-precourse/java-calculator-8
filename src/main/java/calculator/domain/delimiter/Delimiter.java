package calculator.domain.delimiter;

import static calculator.constant.ErrorMessage.DELIMITER_CANNOT_BE_NUMBER;
import static calculator.constant.ErrorMessage.INVALID_DELIMITER_LENGTH;
import static calculator.util.NumberUtils.isNumber;

public class Delimiter {

    private final String delimiter;

    public Delimiter(String delimiter) {
        validate(delimiter);
        this.delimiter = delimiter;
    }

    public String getDelimiter() {
        return delimiter;
    }

    private void validate(String delimiter) {
        if (isNumber(delimiter)) {
            throw new IllegalArgumentException(DELIMITER_CANNOT_BE_NUMBER);
        }

        if (delimiter.length() != 1) {
            throw new IllegalArgumentException(INVALID_DELIMITER_LENGTH);
        }
    }
}