package calculator.parser;

import java.lang.reflect.Array;
import java.util.*;

// 추가 구분자를 추출
public class DelimiterParser {

    // 기본 구분자
    private static final List<String> DEFAULT_DELIMITERS = Arrays.asList(",", ":");

    // 추가 구분자
    private static final String PREFIX = "//";
    private static final String SUFFIX = "\n";

    private static boolean hasCustomDelimiter(String expression) {
        return expression.contains(PREFIX) && expression.contains(SUFFIX);
    }

    private static String extractCustomDelimiter(String expression) {
        int delimiterEndIndex = expression.indexOf((SUFFIX));
        if (delimiterEndIndex <= PREFIX.length()) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }
        return expression.substring(PREFIX.length(), delimiterEndIndex);
    }

    private static String extractBody(String expression) {
        int delimiterEndIndex = expression.indexOf(SUFFIX);
        if (delimiterEndIndex == -1 || delimiterEndIndex == expression.length()-1) {
            throw new IllegalArgumentException("문자열이 비어 있습니다.");
        }
        return expression.substring(delimiterEndIndex+1);
    }

    public static DelimiterParseResult parse(String expression) {
        // 빈 문자열 형태면 기본 구분자와 빈 문자열을 반환함 -> 이후 로직에서 처리
        if (expression==null || expression.isEmpty()) {
            return new DelimiterParseResult(DEFAULT_DELIMITERS, "");
        }

        // 커스텀 구분자를 추가하지 않는 문자열이라면 기본 구분자와 문자열을 반환함
        if (!hasCustomDelimiter(expression)) {
            return new DelimiterParseResult(DEFAULT_DELIMITERS, expression);
        }

        // 커스텀 구분자와 바디를 추출해서 반환
        String customDelimiter = extractCustomDelimiter(expression);
        String body = extractBody(expression);
        List<String> custom_delimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        custom_delimiters.add(customDelimiter);
        return new DelimiterParseResult(Collections.unmodifiableList(custom_delimiters), body);
    }

    // 결과 반환 형태 (구분자 목록(새로운 것 포함), 추출한 바디)
    public static final class DelimiterParseResult {
        private final List<String> delimiters;
        private final String body;

        public DelimiterParseResult(List<String> custom_delimiters, String body) {
            this.delimiters = custom_delimiters;
            this.body = body;
        }

        public List<String> getCustom_delimiters() { return delimiters; }
        public String getBody() { return body; }
    }
}
