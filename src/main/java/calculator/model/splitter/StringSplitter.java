package calculator.model.splitter;

import calculator.model.delimiter.DelimiterResolver;

import java.util.ArrayList;
import java.util.List;

public class StringSplitter {

    private static final int POSITIVE_MIN = 1;

    private final DelimiterResolver delimiterResolver;

    public StringSplitter(DelimiterResolver delimiterResolver) {
        this.delimiterResolver = delimiterResolver;
    }

    public List<Integer> split(String input) {
        SplitPlan plan = delimiterResolver.resolve(input);
        String[] tokens = plan.policy().split(plan.numbers());
        return toPositiveIntegers(tokens);
    }

    private List<Integer> toPositiveIntegers(String[] tokens) {
        List<Integer> numbers = new ArrayList<>(tokens.length);
        for (String token : tokens) {
            String validatedToken = requireNonBlankToken(token);
            numbers.add(parseStrictPositive(validatedToken));
        }
        return numbers;
    }

    private int parseStrictPositive(String token) {
        try {
            int number = Integer.parseInt(token);
            if (number < POSITIVE_MIN) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }

    private String requireNonBlankToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        String trimmedToken = token.trim();
        if (trimmedToken.isEmpty()) {
            throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
        }
        return trimmedToken;
    }
}
