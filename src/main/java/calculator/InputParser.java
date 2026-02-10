package calculator;

final class InputParser {

    private InputParser() {
    }

    static ParsedInput parse(String input) {
        if (input == null || input.isEmpty()) {
            return new ParsedInput(null, "");
        }

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf('\n');
            int escapedNewlineIndex = input.indexOf("\\n");

            int headerEndIndex;
            int markerLength;

            if (newlineIndex >= 0 && (escapedNewlineIndex < 0 || newlineIndex < escapedNewlineIndex)) {
                headerEndIndex = newlineIndex;
                markerLength = 1;
            } else if (escapedNewlineIndex >= 0) {
                headerEndIndex = escapedNewlineIndex;
                markerLength = 2;
            } else {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            if (headerEndIndex <= 2) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            String delimiter = input.substring(2, headerEndIndex);

            if (delimiter.length() != 1) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            String body = input.substring(headerEndIndex + markerLength);
            return new ParsedInput(delimiter.charAt(0), body);
        }

        return new ParsedInput(null, input);
    }

    static final class ParsedInput {
        final Character customDelimiter;
        final String body;

        ParsedInput(Character customDelimiter, String body) {
            this.customDelimiter = customDelimiter;
            this.body = body;
        }
    }
}
