package calculator;

import java.util.ArrayList;
import java.util.List;

final class NumberParser {

    private static final String NON_NUMERIC_TOKEN_ERROR = "숫자가 아닌 값이 포함되었습니다: %s";
    private static final String NEGATIVE_NUMBER_ERROR = "음수는 허용되지 않습니다: %s";

    private NumberParser() {}

    static List<Integer> parse(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(parseToken(token));
        }
        return numbers;
    }

    private static int parseToken(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException(String.format(NON_NUMERIC_TOKEN_ERROR, token));
        }

        if (token.startsWith("-")) {
            throw new IllegalArgumentException(String.format(NEGATIVE_NUMBER_ERROR, token));
        }

        for (char ch : token.toCharArray()) {
            if (!Character.isDigit(ch)) {
                throw new IllegalArgumentException(String.format(NON_NUMERIC_TOKEN_ERROR, token));
            }
        }

        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(String.format(NON_NUMERIC_TOKEN_ERROR, token), exception);
        }
    }
}
