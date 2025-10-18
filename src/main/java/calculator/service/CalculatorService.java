package calculator.service;

import java.util.regex.Pattern;

public class CalculatorService {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";    // \n

    public int calculate(String inputString) {
        if (inputString == null || inputString.isBlank()) {
            return 0;
        }

        String delimiterRegex = DEFAULT_DELIMITER;
        String numberPart = inputString;

        String customDelimiter = findCustomDelimiter(inputString);
        if (customDelimiter != null) {
            delimiterRegex += "|" + Pattern.quote(customDelimiter);     // 기본 구분자 + 커스텀 구분자
            int endIndex = inputString.indexOf(CUSTOM_DELIMITER_SUFFIX);
            numberPart = inputString.substring(endIndex + 2);
        }

        String[] tokens = numberPart.split(delimiterRegex);
        int sum = 0;
        for (String token : tokens) {
            sum += parseAndValidate(token);
        }

        return sum;
    }

    private String findCustomDelimiter(String inputString) {
        if (inputString.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int endIndex = inputString.indexOf(CUSTOM_DELIMITER_SUFFIX);
            if (endIndex > 2) {
                return inputString.substring(2, endIndex);
            }
        }
        return null;
    }

    private int parseAndValidate(String token) {
        try {
            int num = Integer.parseInt(token);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("올바른 숫자 형식이 아닙니다.");
        }
    }
}
