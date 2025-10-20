package calculator.model;

import static calculator.exception.ErrorMessages.INVALID_DELIMITER_SPLIT;
import static calculator.exception.ErrorMessages.NOT_A_NUMBER;
import static calculator.exception.ErrorMessages.OUT_OF_INTEGER;

import java.util.ArrayList;
import java.util.List;

/**
 * 사용자 입력으로부터 Numbers를 생성하는 클래스
 */
public class NumberParser {
    public static Numbers parse(String input, Separator separator) {
        if (input == null || input.trim().isEmpty()) {
            return new Numbers(null);
        }

        String target = input;
        if (separator.isCustom()) {
            target = input.split("\n", 2)[1];
        }

        String regex = separator.toRegex();
        String[] tokens = target.split(regex);
        validateTokens(tokens);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int number = parseAndValidateNumber(token);
            numbers.add(number);
        }

        return new Numbers(numbers);
    }

    private static void validateTokens(String[] tokens) {
        if (tokens.length == 0) { // ex. ":"
            throw new IllegalArgumentException(INVALID_DELIMITER_SPLIT);
        }
        for (String token : tokens) {
            if (token.isEmpty()) { // ex. "1,,2"
                throw new IllegalArgumentException(INVALID_DELIMITER_SPLIT);
            }
        }
    }

    private static int parseAndValidateNumber(String token) {
        try {
            long value = Long.parseLong(token);
            if (value > Integer.MAX_VALUE || value < Integer.MIN_VALUE) {
                throw new IllegalArgumentException(OUT_OF_INTEGER);
            }
            return (int) value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_A_NUMBER);
        }
    }
}
