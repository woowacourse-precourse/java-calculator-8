package model.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserInputString {
    private final String inputString;
    private static Character customDelimiter;
    private static final int CUSTOM_DELIMITER_INDEX = 2;
    private static final Pattern CUSTOM_DELIMITER_FORMAT_REGEX = Pattern.compile("^//(.)\\\\n");
    private static final Pattern BAD_DECIMAL_POINT_USAGE = Pattern.compile(
            "(?<!\\d)\\.(?=\\d)"
                    + "|(?<=\\d)\\.(?!\\d)"
                    + "|(?<!\\d)\\d+(?:\\.\\d+){2,}(?!\\d)"
                    + "|(?<=\\d)\\.\\.(?=\\d)"
    );

    public static UserInputString from(String inputString) {
        return new UserInputString(inputString);
    }

    public UserInputString(String inputString) {
        validate(inputString);
        this.inputString = inputString;
    }

    // 올바른 커스텀 구분자인지 검증하는 메서드
    private void validate(String userInputString) {
        if (userInputString == null) {
            throw new IllegalArgumentException("비어있는 문자열입니다.");
        }

        if (isValidDecimalPointUsage(userInputString)) {
            throw new IllegalArgumentException("올바른 소수점 형태를 사용해주세요.");
        }

        if (startsWithCustomDelimiter(userInputString)) {
            customDelimiter = userInputString.charAt(CUSTOM_DELIMITER_INDEX);

            userInputString = userInputString.substring(5);

            if (isAllowed(customDelimiter) || customDelimiter == ' ') {
                throw new IllegalArgumentException("허용되지 않는 커스텀구분자 입니다.");
            }

            validateChars(userInputString, customDelimiter);
            return;
        }

        validateChars(userInputString, customDelimiter);
    }

    private static boolean isValidDecimalPointUsage(String inputString) {
        return !BAD_DECIMAL_POINT_USAGE.matcher(inputString).find();
    }

    private static boolean startsWithCustomDelimiter(String userInputString) {
        return CUSTOM_DELIMITER_FORMAT_REGEX.matcher(userInputString).lookingAt();
    }

    private static boolean isAllowed(char c) {
        return (c >= '0' && c <= '9') || c == ',' || c == ':' || c == '.';
    }

    private static boolean isAllowed(char c, Character customDelimiter) {
        return isAllowed(c) || ((customDelimiter != null) && (c == customDelimiter));
    }

    private void validateChars(String inputString, Character customDelimiter) {
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (!isAllowed(c, customDelimiter)) {
                throw new IllegalArgumentException("허용되지 않는 문자입니다.");
            }
        }
    }

    public Matcher createMatcher(String regex) {
        return Pattern.compile(regex).matcher(inputString);
    }

}


