package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringCalculator {

    // 기존 "[,:]" 대신, 혼합 사용을 만들기 쉬운 non-capturing 그룹으로 변경
    private static final String DEFAULT_DELIMITERS = "(?:,|:)";
    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);
    private static final Pattern DIGITS_ONLY = Pattern.compile("\\d+"); // 숫자 형식 확인용

    private StringCalculator() {
    }

    public static int add(String input) {
        // 빈 문자열 처리
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String numbers = input;
        String delimiterRegex = DEFAULT_DELIMITERS;

        // 커스텀 구분자 헤더 인식
        Matcher m = CUSTOM_HEADER.matcher(numbers);
        if (m.matches()) {
            String customDelimiter = m.group(1);    // 1글자 구분자
            numbers = m.group(2);                   // 구분자 헤더 이후 본문
            delimiterRegex = Pattern.quote(customDelimiter);
        }

        // 구분자 분리
        String[] tokens = input.split(DEFAULT_DELIMITERS);

        // 숫자 형식 검증
        for (String token : tokens) {
            String trimmed = token.trim();
            if (!DIGITS_ONLY.matcher(trimmed).matches()) {
                throw new IllegalArgumentException("숫자 형식이 아닙니다: " + trimmed);
            }
        }
        
        return 0;
    }
}
