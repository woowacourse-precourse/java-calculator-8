package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

class Parser {
    private static final String DEFAULT_CLASS = ",:";
    private static final char NEWLINE = '\n';

    List<String> parse(String input) {
        if (input != null && input.startsWith("//")) {
            int nl = input.indexOf(NEWLINE);
            if (nl < 0) {
                throw new IllegalArgumentException("커스텀 구분자 형식 오류: 줄바꿈(\\n)이 필요합니다.");
            }
            String delimiterPart = input.substring(2, nl);
            if (delimiterPart.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 1문자여야 합니다.");
            }
            char custom = delimiterPart.charAt(0);
            if (Character.isISOControl(custom)) {
                throw new IllegalArgumentException("커스텀 구분자에 제어문자는 사용할 수 없습니다.");
            }

            String body = input.substring(nl + 1);
            if (body.isEmpty()) {
                throw new IllegalArgumentException("본문이 비어 있습니다.");
            }

            // 기본 [, :] + 커스텀 1문자를 모두 구분자로 허용
            String regex = "(?:[" + DEFAULT_CLASS + "]|" + Pattern.quote(String.valueOf(custom)) + ")";
            return Arrays.asList(body.split(regex, -1));
        }

        // 커스텀 헤더가 없으면 기본 구분자만
        return parseDefault(input);
    }

    List<String> parseDefault(String input) {
        return Arrays.asList(input.split("[" + DEFAULT_CLASS + "]", -1));
    }
}