package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private static final String DEFAULT_DELIMITERS = ",|:"; // 기본 구분자
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\n(.*)");

    private final String input;

    public Parser(String input) {
        this.input = input;
    }

    public String[] parse() {
        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            String customDelimiter = Pattern.quote(matcher.group(1)); // 세미콜론 같은 특수문자 안전하게 처리
            String numbers = matcher.group(2);
            return numbers.split(customDelimiter);
        }

        // 기본 구분자 사용
        return input.split(DEFAULT_DELIMITERS);
    }
}