package calculator.input.strategy;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;
import calculator.parsing.RegexRecord;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonDelimiterStrategy implements DelimiterStrategy {
    private static final String JSON_PREFIX = "{";
    private static final String JSON_SUFFIX = "}";

    private static final Pattern REGEX_PATTERN = Pattern.compile("\"regex\"\\s*:\\s*\"([^\"]+)\"");
    private static final Pattern NUMBERS_PATTERN = Pattern.compile("\"numbers\"\\s*:\\s*\"([^\"]+)\"");

    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.startsWith(JSON_PREFIX) && input.endsWith(JSON_SUFFIX);
    }

    @Override
    public ParseContext parse(String input) {
        String trimmed = input.trim();

        String regexValue = extractValue(trimmed, REGEX_PATTERN);
        String numbersValue = extractValue(trimmed, NUMBERS_PATTERN);

        // regexValue가 여러 개의 구분자를 포함할 수 있는 경우 처리
        String[] delimiters = regexValue.split("\\|");
        RegexRecord regexRecord = RegexFactory.getCustomRegex(delimiters);

        return new ParseContext(
                new InputRecord(numbersValue),
                regexRecord
        );
    }

    private String extractValue(String input, Pattern pattern) {
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("JSON 입력에서 필드를 찾을 수 없습니다: " + pattern.pattern());
    }
}
