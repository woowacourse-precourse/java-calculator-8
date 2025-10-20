package parser;

import calculator.error.ErrorMessages;

import java.util.List;

public class DefaultInputParser implements InputParser {
    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";

    private final CustomDelimiterParser customDelimiterParser = new CustomDelimiterParser();

    @Override
    public List<String> parse(String input) {
        if (input == null || input.isBlank()) {
            return List.of(); // 빈 입력은 합계 0
        }

        // 커스텀 구분자 케이스
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return customDelimiterParser.parse(input);
        }

        // 기본 구분자(쉼표, 콜론)
        String[] tokens = input.split(DEFAULT_DELIMITERS, -1);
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