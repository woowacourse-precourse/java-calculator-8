package calculator;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class OperandProcessor {

    public static final String DEFAULT_DELIMITER = ",:";
    public static final String MINUS = "-";
    public static final String CUSTOM_DELIMITER_PREFIX = "//";
    public static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    public static final int CUSTOM_DELIMITER_MAX_LENGTH = 1;

    public ArrayList<Integer> parseOperands(String userInput) {
        String delimiter = parseDelimiter(userInput);
        String digitTokens = parseDigitTokens(userInput); // 숫자 추출 대상이 되는 문자열 ("//.\n"와 같은 구분자 지정용 문자열 제외)

        ArrayList<Integer> operands = new ArrayList<>();
        StringTokenizer tokenizer = new StringTokenizer(digitTokens, delimiter);
        while (tokenizer.hasMoreTokens()) {
            operands.add(parseToPositiveInt(tokenizer.nextToken()));
        }

        return operands;
    }

    private String parseDelimiter(String userInput) {
        String delimiter = DEFAULT_DELIMITER;

        // 커스텀 구분자를 사용하는 경우
        if (userInput.startsWith(CUSTOM_DELIMITER_PREFIX) && userInput.contains(CUSTOM_DELIMITER_SUFFIX)) {
            delimiter = extractCustomDelimiter(userInput);
        }

        return delimiter;
    }

    private String parseDigitTokens(String userInput) {
        String digitTokens = userInput;

        // 커스텀 구분자를 사용하는 경우
        if (userInput.startsWith(CUSTOM_DELIMITER_PREFIX) && userInput.contains(CUSTOM_DELIMITER_SUFFIX)) {
            digitTokens = userInput.substring(userInput.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length());
        }

        return digitTokens;
    }

    private String extractCustomDelimiter(String userInput) {
        int startIdx = CUSTOM_DELIMITER_PREFIX.length();
        int endIdx = userInput.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = userInput.substring(startIdx, endIdx);
        validateCustomDelimiter(customDelimiter);
        return customDelimiter;
    }

    private void validateCustomDelimiter(String customDelimiter) {
        if (customDelimiter.length() > CUSTOM_DELIMITER_MAX_LENGTH) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자만 가능합니다.");
        }
        if (customDelimiter.isBlank() || customDelimiter.charAt(0) >= 48 && customDelimiter.charAt(0) <= 57
                || customDelimiter.equals(MINUS) || DEFAULT_DELIMITER.contains(customDelimiter)) {
            throw new IllegalArgumentException("사용할 수 없는 커스텀 구분자입니다.");
        }
    }

    private int parseToPositiveInt(String token) {
        int number;
        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다 : " + token);
        }

        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용하지 않습니다: " + number);
        }

        return number;
    }

}
