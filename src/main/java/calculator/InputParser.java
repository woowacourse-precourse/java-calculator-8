package calculator;

final class InputParser {

    private static final String CUSTOM_PREFIX = "//";
    private static final char NEW_LINE = '\n';
    private static final String INVALID_DECLARATION_ERROR = "올바르지 않은 커스텀 구분자 선언입니다.";
    private static final String INVALID_DELIMITER_LENGTH_ERROR = "커스텀 구분자는 한 글자여야 합니다.";
    private static final String LITERAL_NEW_LINE = "\\n";

    private InputParser() {}

    static ParsedInput parse(String raw) {
        String normalized = raw.replace(LITERAL_NEW_LINE, String.valueOf(NEW_LINE));

        if (!normalized.startsWith(CUSTOM_PREFIX)) {
            return new ParsedInput(null, normalized);
        }

        int delimiterEndIndex = normalized.indexOf(NEW_LINE);
        if (delimiterEndIndex <= CUSTOM_PREFIX.length()) {
            throw new IllegalArgumentException(INVALID_DECLARATION_ERROR);
        }

        String delimiter = normalized.substring(CUSTOM_PREFIX.length(), delimiterEndIndex);
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException(INVALID_DELIMITER_LENGTH_ERROR);
        }
        String numbers = normalized.substring(delimiterEndIndex + 1);
        return new ParsedInput(delimiter, numbers);
    }

    static final class ParsedInput {
        private final String customDelimiter;
        private final String numbers;

        ParsedInput(String customDelimiter, String numbers) {
            this.customDelimiter = customDelimiter;
            this.numbers = numbers;
        }

        String customDelimiter() {
            return customDelimiter;
        }

        String numbers() {
            return numbers;
        }

        boolean hasCustomDelimiter() {
            return customDelimiter != null;
        }
    }
}
