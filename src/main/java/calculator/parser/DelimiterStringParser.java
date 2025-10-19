package calculator.parser;

import static calculator.constants.ExceptionMessage.CUSTOM_DELIMITER_CANNOT_BE_NUMBER;
import static calculator.constants.ExceptionMessage.INVALID_INPUT_FORMAT;

import calculator.domain.NumberValue;
import calculator.domain.NumberValues;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterStringParser implements Parser {
    private static final String SPLIT_DELIMITER_REGEX_PREFIX = "[,|:";
    private static final String SPLIT_DELIMITER_REGEX_SUFFIX = "]";
    private static final String SPLIT_CUSTOM_DELIMITER_REGEX_PREFIX = "|";
    private static final String CUSTOM_DELIMITER = "customDelimiter";
    private static final String EXPRESSION = "expression";
    private static final Pattern INPUT_PARSE_REGEX = Pattern.compile
            ("(^//(?<" + CUSTOM_DELIMITER + ">.)\\\\n)?(?<" + EXPRESSION + ">.*)");

    public NumberValues parse(String input) {
        input = normalizeInput(input);
        Matcher matcher = buildMatcher(input);

        String expression = matcher.group(EXPRESSION);

        String splitRegex = buildSplitRegex(matcher);
        String[] split = expression.split(splitRegex);
        return toNumberValues(split);
    }

    private static String normalizeInput(String input) {
        return input.trim();
    }

    private Matcher buildMatcher(String input) {
        Matcher matcher = INPUT_PARSE_REGEX.matcher(input);
        if (!matcher.find()) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT.getMessage());
        }
        return matcher;
    }

    private String buildSplitRegex(Matcher matcher) {
        StringBuilder splitRegex = new StringBuilder();
        splitRegex.append(SPLIT_DELIMITER_REGEX_PREFIX);
        setCustomRegexIfExists(matcher, splitRegex);
        splitRegex.append(SPLIT_DELIMITER_REGEX_SUFFIX);
        return splitRegex.toString();
    }

    private void setCustomRegexIfExists(Matcher matcher, StringBuilder splitRegex) {
        String customDelimiter = matcher.group(CUSTOM_DELIMITER);
        if (customDelimiter != null) {
            validateIsNotNumber(customDelimiter);
            splitRegex.append(SPLIT_CUSTOM_DELIMITER_REGEX_PREFIX).append(customDelimiter);
        }
    }

    private void validateIsNotNumber(String customDelimiter) {
        if (customDelimiter.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException(CUSTOM_DELIMITER_CANNOT_BE_NUMBER.getMessage());
        }
    }

    private NumberValues toNumberValues(String[] split) {
        return new NumberValues(toNumberValueList(split));
    }

    private List<NumberValue> toNumberValueList(String[] split) {
        return Arrays.stream(split).map(NumberValue::new).toList();
    }
}
