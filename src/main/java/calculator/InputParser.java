package calculator;

final class InputParser {

    private static final String CUSTOM_PREFIX = "//";
    private static final char NEW_LINE = '\n';

    private InputParser() {}

    static ParsedInput parse(String raw) {
        if (raw == null) {
            return new ParsedInput(null, "");
        }

        String normalized = normalize(raw);

        if (!normalized.startsWith(CUSTOM_PREFIX)) {
            return new ParsedInput(null, normalized);
        }

        int delimiterEndIndex = normalized.indexOf(NEW_LINE);
        if (delimiterEndIndex <= CUSTOM_PREFIX.length()) {
            throw new IllegalArgumentException("올바르지 않은 커스텀 구분자 선언입니다.");
        }

        String delimiter = normalized.substring(CUSTOM_PREFIX.length(), delimiterEndIndex);
        String numbers = normalized.substring(delimiterEndIndex + 1);
        return new ParsedInput(delimiter, numbers);
    }

    private static String normalize(String raw) {
        return raw.replace("\\n", "\n");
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
