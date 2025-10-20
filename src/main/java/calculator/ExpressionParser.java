package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

final class ExpressionParser {
    private static final String HEADER_PREFIX = "//";
    private static final String LITERAL_N = "\\n";

    ParsedExpression parse(String raw) {
        // 기본 구분자 세팅
        List<String> delimiters = new ArrayList<>();
        delimiters.add(Pattern.quote(","));
        delimiters.add(Pattern.quote(":"));

        // 커스텀 구분자가 없는 경우
        if (raw == null || !raw.startsWith(HEADER_PREFIX)) {
            return new ParsedExpression(List.copyOf(delimiters), raw == null ? "" : raw);
        }

        // 개행('\n') 위치
        int idx = raw.indexOf('\n');
        int sepLen = 1;

        // 리터럴 "\n" 위치
        if (idx < 0) {
            idx = raw.indexOf(LITERAL_N);
            sepLen = 2;
        }

        if (idx <= 2) {
            throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
        }

        String custom = raw.substring(2, idx);
        if (custom.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        delimiters.add(Pattern.quote(custom));

        String payload = raw.substring(idx + sepLen);
        return new ParsedExpression(List.copyOf(delimiters), payload);
    }
}