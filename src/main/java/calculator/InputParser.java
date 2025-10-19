package calculator;

final class InputParser {

    private static final String CUSTOM_PREFIX = "//";
    private static final char NEW_LINE = '\n';

    private InputParser() {}

    static ParsedInput parse(String raw) {
        if (raw == null) {
            return new ParsedInput(null, "");
        }

        if (!raw.startsWith(CUSTOM_PREFIX)) {
            return new ParsedInput(null, raw);
        }

        int delimiterEndIndex = raw.indexOf(NEW_LINE);
        if (delimiterEndIndex <= CUSTOM_PREFIX.length()) {
            throw new IllegalArgumentException("올바르지 않은 커스텀 구분자 선언입니다.");
        }

        String delimiter = raw.substring(CUSTOM_PREFIX.length(), delimiterEndIndex);
        String numbers = raw.substring(delimiterEndIndex + 1);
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
