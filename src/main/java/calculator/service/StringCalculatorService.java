package calculator.service;

import java.util.regex.Pattern;

public class StringCalculatorService {
    private static final String DEFAULT_DELIMS = "[,:]";

    public int add(String input) {
        if (isEmpty(input)) {
            return 0;
        }

        Parsed parsed = parse(input);
        String[] tokens = tokenize(parsed.numbers, parsed.delimRegex);
        validate(tokens);
        return sum(tokens);
    }

    private boolean isEmpty(String s) {
        return s == null || s.isEmpty();
    }

    private Parsed parse(String input) {
        if (!input.startsWith("//")) {
            return new Parsed(DEFAULT_DELIMS, input);
        }

        int nl = input.indexOf('\n');
        if (nl < 0) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }

        String custom = input.substring(2, nl);
        if (custom.isEmpty()) {
            throw new IllegalArgumentException("구분자가 비어 있습니다.");
        }

        String delimRegex = Pattern.quote(custom);
        String numbers = input.substring(nl + 1);
        return new Parsed(delimRegex, numbers);
    }

    private String[] tokenize(String numbers, String delimRegex) {
        if (numbers.isEmpty()) {
            return new String[0];
        }
        if (DEFAULT_DELIMS.equals(delimRegex)) {
            return numbers.split(DEFAULT_DELIMS, -1);
        }
        return numbers.split(delimRegex, -1);
    }

    private void validate(String[] tokens) {
        for (String t : tokens) {
            if (t == null || t.isEmpty()) {
                throw new IllegalArgumentException("빈 숫자 토큰이 포함되어 있습니다.");
            }
            if (!t.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되었습니다.");
            }
            int v = Integer.parseInt(t);
            if (v < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
        }
    }

    private int sum(String[] tokens) {
        int total = 0;
        for (String t : tokens) {
            total += Integer.parseInt(t);
        }
        return total;
    }

    private static final class Parsed {
        final String delimRegex;
        final String numbers;

        Parsed(String d, String n) {
            this.delimRegex = d;
            this.numbers = n;
        }
    }
}
