package calculator.service;

import java.util.regex.Pattern;

public class CustomDelimiterParser {

    private static final String LINE_BREAK = "\n";
    private static final String CUSTOM_PREFIX = "//";

    public ParsedInput parse(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 아닙니다.");
        }

        String[] split = input.split(LINE_BREAK, 2);
        if (split.length < 2) {
            throw new IllegalArgumentException("입력 문자열 형식이 잘못되었습니다. (\\n 기준 분리 실패)");
        }

        String delimiterPart = split[0].substring(2);
        String body = split[1];

        validateDelimiter(delimiterPart);

        System.out.println("👉 커스텀 구분자: " + delimiterPart);
        System.out.println("👉 본문 문자열: " + body);
        System.out.println("👉 숫자 구분 함수 호출 예정");

        return new ParsedInput(delimiterPart, body);
    }

    private void validateDelimiter(String delimiter) {
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자만 가능합니다.");
        }
        if (delimiter.matches("[0-9]")) {
            throw new IllegalArgumentException("숫자는 구분자로 사용할 수 없습니다.");
        }
        if (Pattern.compile("[*|.+?^${}()\\[\\]\\\\]").matcher(delimiter).find()) {
            System.out.println("⚠️ 정규식 특수문자 감지됨 → escape 처리 필요");
        }
    }

    public static class ParsedInput {

        private final String delimiter;
        private final String body;

        public ParsedInput(String delimiter, String body) {
            this.delimiter = delimiter;
            this.body = body;
        }

        public String getDelimiter() {
            return delimiter;
        }

        public String getBody() {
            return body;
        }
    }
}
