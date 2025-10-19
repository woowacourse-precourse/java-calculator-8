package calculator;

public class InputParser {

    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final String CUSTOM_DELIMITERS_PREFIX = "//";
    private static final String CUSTOM_DELIMITERS_SUFFIX = "\\n";
    private static final int CUSTOM_DELIMITERS_START_IDX = 0;
    private static final int CUSTOM_DELIMITERS_IDX = 2;
    private static final int CUSTOM_DELIMITERS_END_IDX = 4;

    public static int[] parseToInt(String input) {

        String regex = makeRegex(input);
        String numbers = hasCustomDelimiter(regex) ? input.substring(CUSTOM_DELIMITERS_END_IDX + 1) : input;

        String[] tokens = numbers.split(regex);
        int[] result = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].isEmpty()) {
                result[i] = 0;
                continue;
            }

            validateToken(tokens[i]);

            result[i] = Integer.parseInt(tokens[i]);
        }
        return result;
    }

    private static String makeRegex(String input) {
        StringBuilder regex = new StringBuilder(DEFAULT_DELIMITERS);

        Character customDelimiter = getCustomDelimiter(input);
        if (customDelimiter != null) {
            regex.append('|').append(customDelimiter);
        }

        return regex.toString();
    }

    private static boolean hasCustomDelimiter(String regex) {
        return regex.length() != DEFAULT_DELIMITERS.length();
    }

    private static Character getCustomDelimiter(String input) {
        if (input.length() < CUSTOM_DELIMITERS_END_IDX + 1) {
            return null;
        }

        String coordinate = input.substring(CUSTOM_DELIMITERS_START_IDX, CUSTOM_DELIMITERS_END_IDX + 1);

        if (!coordinate.startsWith(CUSTOM_DELIMITERS_PREFIX) || !coordinate.endsWith(CUSTOM_DELIMITERS_SUFFIX)) {
            return null;
        }

        return input.charAt(CUSTOM_DELIMITERS_IDX);
    }

    private static void validateToken(String token) {
        if (!token.matches("\\d+")) {
            throw new IllegalArgumentException("문자열에 설정하지 않은 구분자 문자가 존재합니다.");
        }

        if (token.length() > 9) {
            throw new IllegalArgumentException("더하기에 사용될 숫자는 9자리 이내로 입력해주세요.");
        }
    }
}
