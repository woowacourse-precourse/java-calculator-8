package calculator.domain.parse;

import static calculator.exception.error.ErrorMessage.INVALID_CUSTOM_DELIMITER_REGISTRATION;

import calculator.domain.parse.dto.ParingResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterParser {

    private static final String DEFAULT_REGEX = ",|:";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//([^0-9/])\\\\n(.*)");

    public ParingResult parse(String input) {

        if (input == null || input.isBlank()) {
            return new ParingResult(DEFAULT_REGEX, "");
        }

        input = input.trim();
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            return handleCustomDelimiter(matcher);
        }

        return handleDefaultDelimiter(input);
    }

    private ParingResult handleCustomDelimiter(Matcher matcher) {

        String customDelimiter = matcher.group(1);
        String parsedInput = matcher.group(2);

        if (unAllowedCharacter(parsedInput, customDelimiter)) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        if (isDefaultDelimiter(customDelimiter)) {
            return new ParingResult(DEFAULT_REGEX, parsedInput);
        }

        return new ParingResult(DEFAULT_REGEX + "|" + Pattern.quote(customDelimiter), parsedInput);
    }

    private ParingResult handleDefaultDelimiter(String input) {

        if (unAllowedCharacter(input, "")) {
            throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        return new ParingResult(DEFAULT_REGEX, input);
    }

    private boolean isDefaultDelimiter(String delimiter) {
        return delimiter.equals(",") || delimiter.equals(":");
    }

    private boolean unAllowedCharacter(String input, String customDelimiter) {
        String delimiterRule = ",:" + Pattern.quote(customDelimiter);
        Pattern dynamicInvalidPattern = Pattern.compile("[^" + delimiterRule + "0-9\\s]");
        return dynamicInvalidPattern.matcher(input).find();
    }
}
