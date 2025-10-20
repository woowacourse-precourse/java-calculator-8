package parser;

import calculator.error.ErrorMessages;

import java.util.List;
import java.util.regex.Pattern;

public class CustomDelimiterParser {

    private static final String DEFAULT_DELIMITERS = "[,:]";
    private static final String NEW_LINE_LITERAL = "\\n";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final int INVALID_INDEX = -1;

    /**
     * 커스텀 구분자 형태의 입력을 파싱하여 토큰 리스트로 반환한다.
     * 예: //;\n1;2;3
     */
    public List<String> parse(String input) {
        int delimiterIndex = input.indexOf(NEW_LINE_LITERAL);
        if (delimiterIndex == INVALID_INDEX) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_CUSTOM_DELIMITER);
        }

        String customDelimiter = extractCustomDelimiter(input, delimiterIndex);
        String numbersPart = extractNumbersPart(input, delimiterIndex);
        String combinedDelimiter = buildCombinedDelimiter(customDelimiter);

        String[] tokens = numbersPart.split(combinedDelimiter, -1);
        validateTokens(tokens);
        return List.of(tokens);
    }

    private String extractCustomDelimiter(String input, int delimiterIndex) {
        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterIndex);
    }

    private String extractNumbersPart(String input, int delimiterIndex) {
        return input.substring(delimiterIndex + NEW_LINE_LITERAL.length());
    }

    private String buildCombinedDelimiter(String customDelimiter) {
        return DEFAULT_DELIMITERS + "|" + Pattern.quote(customDelimiter);
    }

    private void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException(ErrorMessages.EMPTY_TOKEN);
            }
        }
    }
}