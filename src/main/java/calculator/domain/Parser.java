package calculator.domain;

import static calculator.domain.Constants.*;

public class Parser {
    private Parser() {}

    public static String[] parse(String input) {
        return input.split(DEFAULT_DELIMITER, -1);
    }
}