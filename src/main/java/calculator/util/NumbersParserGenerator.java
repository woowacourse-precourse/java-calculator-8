package calculator.util;

import calculator.domain.CustomNumbersParser;
import calculator.domain.DefaultNumbersParser;
import calculator.domain.NumbersParser;
import calculator.exception.ErrorCode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumbersParserGenerator {

    private static final String CUSTOM_DELIMITER_GROUP_NAME = "customDelimiter";
    private static final String NUMBERS_GROUP_NAME = "numbers";
    private static final String CUSTOM_DELIMITER_REGEX = "//(?<%s>\\D)\\\\n(?<%s>(\\d+\\D+)*\\d+)"
            .formatted(CUSTOM_DELIMITER_GROUP_NAME, NUMBERS_GROUP_NAME);
    private static final String DEFAULT_DELIMITER_REGEX = "(?<%s>(\\d+[,:])*\\d+)"
            .formatted(NUMBERS_GROUP_NAME);

    public static NumbersParser generate(String input) {
        Pattern customDelimiterPattern = Pattern.compile(CUSTOM_DELIMITER_REGEX);
        Matcher matcher = customDelimiterPattern.matcher(input);
        if (matcher.matches()) {
            return new CustomNumbersParser(
                    matcher.group(CUSTOM_DELIMITER_GROUP_NAME),
                    matcher.group(NUMBERS_GROUP_NAME)
            );
        }

        Pattern defaultDelimiterPattern = Pattern.compile(DEFAULT_DELIMITER_REGEX);
        matcher = defaultDelimiterPattern.matcher(input);
        if (matcher.matches()) {
            return new DefaultNumbersParser(matcher.group(NUMBERS_GROUP_NAME));
        }

        throw new IllegalArgumentException(ErrorCode.INVALID_INPUT.getMessage());
    }
}
