package calculator;

import java.util.regex.Pattern;

public class StringCalculator {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final int CUSTOM_DELIMITER_SUFFIX_LENGTH = 2;

    public int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        String[] numberTokens = parseNumbers(input);
        return calculateSum(numberTokens);
    }

    private int calculateSum(String[] numberTokens) {
        int sum = 0;
        for (String numberToken : numberTokens) {
            validateNumberFormat(numberToken);
            int parsedNumber = Integer.parseInt(numberToken);
            sum += parsedNumber;
        }
        return sum;
    }

    private String[] parseNumbers(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return parseCustomDelimiter(input);
        } else {
            return input.split(",|:");
        }
    }

    private String[] parseCustomDelimiter(String input) {

        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex <= 2) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
        }

        String delimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
        String numbersString = input.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX_LENGTH);
        if (numbersString.isEmpty()) {
            throw new IllegalArgumentException("구분자 뒤에 계산할 숫자를 입력해주세요.");
        }

        return numbersString.split(Pattern.quote(delimiter));
    }

    private void validateNumberFormat(String numberString) {
        if (numberString.isEmpty()) {
            throw new IllegalArgumentException("구분자 사이에 빈 값이 있습니다.");
        }
        
        try {
            int num = Integer.parseInt(numberString);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 사용할 수 없습니다.");
            }
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}

