package parser;

import calculator.error.ErrorMessages;

import java.util.List;
import java.util.regex.Pattern;

public class DefaultInputParser implements InputParser {
    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String NEW_LINE_LITERAL = "\\n";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final int INVALID_INDEX = -1;

    @Override
    public List<String> parse(String input) {
        if (input == null || input.isBlank()) {
            return List.of(); // 빈 입력은 합계 0
        }

        // 커스텀 구분자 케이스
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return parseCustomDelimited(input);
        }

        // 기본 구분자(쉼표, 콜론)
        String[] tokens = input.split(DEFAULT_DELIMITERS, -1);
        validateTokens(tokens);
        return List.of(tokens);
    }

    private List<String> parseCustomDelimited(String input) {
        int delimiterIndex = input.indexOf(NEW_LINE_LITERAL);
        if (delimiterIndex == INVALID_INDEX) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_CUSTOM_DELIMITER);
        }

        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterIndex);
        String numbersPart = input.substring(delimiterIndex + NEW_LINE_LITERAL.length());

        // 기본 + 커스텀 구분자 병합
        String combinedDelimiter = DEFAULT_DELIMITERS + "|" + Pattern.quote(customDelimiter);
        String[] tokens = numbersPart.split(combinedDelimiter, -1);
        validateTokens(tokens);
        return List.of(tokens);
    }

    private void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException(ErrorMessages.EMPTY_TOKEN);
            }
        }
    }
}