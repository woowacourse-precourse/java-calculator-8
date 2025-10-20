package calculator.model;

import java.util.regex.Matcher;

public class DelimiterParser {

    // 커스텀 구분자를 처리하는 함수
    public String handleCustomDelimiter(String input, StringBuilder delimitersBuilder) {
        Matcher customPatternMatcher = RegexPatterns.CUSTOM_PATTERN.matcher(input);
        if (customPatternMatcher.matches()) {
            String customDelimiter = customPatternMatcher.group(1);
            if (delimitersBuilder.indexOf(customDelimiter) != -1) { // 기본 구분자일 경우
                throw new IllegalArgumentException("커스텀 구분자는 기본 구분자 외의 문자로 지정해야 합니다. value: "
                        + customDelimiter);
            } else if (customDelimiter.matches("\\d")) { // 숫자일 경우
                throw new IllegalArgumentException("커스텀 구분자는 숫자로 지정할 수 없습니다. value: "
                        + customDelimiter);
            } else if (customDelimiter.equals("-")) { // '-'일 경우
                throw new IllegalArgumentException("커스텀 구분자는 음수를 표현하는 문자인 '-'로 지정할 수 없습니다. value: "
                        + customDelimiter);
            }

            // 커스텀 구분자 저장
            delimitersBuilder.append(customDelimiter);

            return customPatternMatcher.group(2);
        } else {
            return input;
        }
    }
}
