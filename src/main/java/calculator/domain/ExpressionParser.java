package calculator.domain;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ExpressionParser {
    private static final String DEFAULT_DELIMITERS = ",|:";

    public List<BigInteger> parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력 값은 NULL일 수 없습니다.");
        }
        if (input.isBlank()) {
            return List.of(BigInteger.ZERO);
        }

        String delimiters = DEFAULT_DELIMITERS;
        String expression = input;

        if (expression.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");

            if (newlineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }

            String customDelimiter = input.substring(2, newlineIndex);

            if (customDelimiter.chars().anyMatch(Character::isDigit)) {
                throw new IllegalArgumentException("커스텀 구분자에 숫자를 포함할 수 없습니다.");
            }

            customDelimiter = customDelimiter.chars()
                    .distinct()
                    .collect(StringBuilder::new,
                            StringBuilder::appendCodePoint,
                            StringBuilder::append)
                    .toString();

            StringBuilder sb = new StringBuilder(DEFAULT_DELIMITERS);
            for (char c : customDelimiter.toCharArray()) {
                sb.append("|").append(Pattern.quote(String.valueOf(c)));
            }

            delimiters = sb.toString();
            expression = input.substring(newlineIndex + 2);
        }

        validateDelimiterOrder(expression, delimiters);

        return extractNumbers(expression, delimiters);
    }

    private void validateDelimiterOrder(String expression, String delimiters) {
        if (expression.matches("^(" + delimiters + ").*")
                || expression.matches(".*(" + delimiters + ")$")
                || expression.matches(".*(" + delimiters + "){2,}.*")) {
            throw new IllegalArgumentException("구분자와 양수 등장 패턴이 올바르지 않습니다.");
        }
    }

    private List<BigInteger> extractNumbers(String expression, String delimiters) {
        String[] tokens = expression.split(delimiters);
        List<BigInteger> result = new ArrayList<>();

        for (String token : tokens) {
            if (token.isBlank()) continue;
            try {
                BigInteger n = new BigInteger(token.trim());
                if (n.compareTo(BigInteger.ZERO) <= 0) {
                    throw new IllegalArgumentException("양수만 입력할 수 있습니다.");
                }
                result.add(n);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력할 수 있습니다.");
            }
        }

        return result;
    }
}
