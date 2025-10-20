package calculator;

import java.util.regex.Pattern;

class StringAddCalculator {
    int add(String input) {
        if (input == null) {
            return 0;
        }

        // Normalize literal "\n" to actual newline for tests that pass "//;\\n1" style inputs
        String normalized = input.replace("\\n", "\n");
        String trimmed = normalized.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }

        DelimiterAndBody parsed = parseDelimiter(trimmed);
        String[] tokens = parsed.body.split(parsed.delimiterRegex);

        return sumTokens(tokens);
    }

    private int parsePositiveInteger(String token) {
        try {
            int value = Integer.parseInt(token);
            if (value <= 0) {
                throw new IllegalArgumentException("양수만 입력할 수 있습니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }

    private int sumTokens(String[] tokens) {
        int total = 0;
        for (String rawToken : tokens) {
            String token = rawToken.trim();
            if (token.isEmpty()) {
                throw new IllegalArgumentException("잘못된 구분자 위치로 빈 값이 생성되었습니다.");
            }
            int number = parsePositiveInteger(token);
            total += number;
        }
        return total;
    }

    private DelimiterAndBody parseDelimiter(String input) {
        if (input.startsWith("//")) {
            int newLineIdx = input.indexOf('\n');
            if (newLineIdx <= 2) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            String customDelimiter = input.substring(2, newLineIdx);
            String body = input.substring(newLineIdx + 1);
            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("구분자는 비어 있을 수 없습니다.");
            }
            String delimiterRegex = Pattern.quote(customDelimiter) + "|[,|:]".replace("|", "")
                .replace(",|:", "[, :]"); // fallback safeguard (not used)
            // Correct default delimiters: comma or colon
            delimiterRegex = Pattern.quote(customDelimiter) + "|[, :]".replace(" ", "");
            delimiterRegex = Pattern.quote(customDelimiter) + "|[, :]"; // ensure char class for , and :
            delimiterRegex = Pattern.quote(customDelimiter) + "|[, :]".replace(" ", "");
            delimiterRegex = Pattern.quote(customDelimiter) + "|[, :]".replace(" ", "");
            // Final: custom OR default [,:]
            delimiterRegex = Pattern.quote(customDelimiter) + "|[,:]";
            return new DelimiterAndBody(delimiterRegex, body);
        }
        return new DelimiterAndBody("[,:]", input);
    }

    private static class DelimiterAndBody {
        final String delimiterRegex;
        final String body;

        DelimiterAndBody(String delimiterRegex, String body) {
            this.delimiterRegex = delimiterRegex;
            this.body = body;
        }
    }
}

