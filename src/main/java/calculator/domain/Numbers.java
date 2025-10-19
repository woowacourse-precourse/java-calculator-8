package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<Integer> values;

    public Numbers(final String[] tokens) {
        this.values = parseAndValidate(tokens);
    }

    private List<Integer> parseAndValidate(final String[] tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(parseNumber(token));
        }
        return numbers;
    }

    private int parseNumber(final String token) {
        validateNotEmpty(token);
        int number = parseInteger(token);
        validatePositive(number);
        return number;
    }

    private void validateNotEmpty(final String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("빈 문자열은 숫자로 변환할 수 없습니다.");
        }
    }

    private int parseInteger(final String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + token + "'은(는) 숫자가 아닙니다.");
        }
    }

    private void validatePositive(final int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
        }
    }

    public int sum() {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }
}