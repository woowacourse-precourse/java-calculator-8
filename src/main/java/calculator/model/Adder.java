package calculator.model;

import java.util.ArrayList;
import java.util.List;

public class Adder {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_DELIMITER_PATTERN = "//(.)\n";

    public int sumByWhitespace(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String trimmed = input.trim();
        String[] tokens = parseTokens(trimmed);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int number = parseNumber(token);
            validatePositive(number);
            numbers.add(number);
        }

        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    private String[] parseTokens(String input) {
        if (input.startsWith("//") && (input.contains("\n") || input.contains("\\n"))) {
            return parseWithCustomDelimiter(input);
        }
        return input.split(DEFAULT_DELIMITER);
    }

    private String[] parseWithCustomDelimiter(String input) {
        int newlineIndex = input.indexOf("\n");
        if (newlineIndex == -1) {
            newlineIndex = input.indexOf("\\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
            input = input.replace("\\n", "\n");
            newlineIndex = input.indexOf("\n");
        }
        
        String customDelimiter = input.substring(2, newlineIndex);
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }
        
        String numbersPart = input.substring(newlineIndex + 1);
        return numbersPart.split(escapeRegex(customDelimiter));
    }

    private String escapeRegex(String delimiter) {
        return delimiter.replaceAll("[\\[\\]{}()*+?.\\\\^$|]", "\\\\$0");
    }

    private int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 입력: " + token);
        }
    }

    private void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
        }
    }
}