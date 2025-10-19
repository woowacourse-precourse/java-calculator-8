package calculator.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterParser {

    // 기본 구분자
    private static final String DEFAULT_DELIMITERS = ",|:";

    // 커스텀 구분자 등록 패턴
    //  - \r?\n : 운영체제 간 개행 문자 차이를 허용하기 위함 (Windows / Unix)
    //  - (.+)  : 두 글자 이상의 커스텀 구분자도 허용
    //  - (.*)  : 전체 캡처
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.+)\r?\n(.*)");

    public static String extractDelimiters(String input) {
        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        boolean hasCustom = matcher.matches();

        if (hasCustom) {
            String customDelimiter = matcher.group(1);
            return String.format("%s|%s", DEFAULT_DELIMITERS, Pattern.quote(customDelimiter));
        }
        if (input.startsWith("//")) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. (예: //;\\n1;2;3)");
        }
        return DEFAULT_DELIMITERS;
    }

    // 커스텀 구분자 등록 부분 제거
    public static String removeDelimiterSection(String input) {
        if (input == null || input.isBlank()) return "";

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            return matcher.group(2);
        }
        return input;
    }
}
