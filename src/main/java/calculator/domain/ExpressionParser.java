package calculator.domain;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class ExpressionParser {
    private static final String DEFAULT_DELIMITERS = ",|:";

    public List<BigInteger> parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력 값은 NULL일 수 없습니다.");
        }
        if (input.isBlank()) {
            return List.of(BigInteger.ZERO);
        }

        return extractNumbers(input, DEFAULT_DELIMITERS);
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
