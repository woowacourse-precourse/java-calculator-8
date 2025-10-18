package calculator.service;

import java.util.regex.Pattern;

public class CalculatorService {
    public int calculate(String inputString) {
        if (inputString == null || inputString.isBlank()) {
            return 0;
        }

        String delimiterRegex = "[,:]";
        String numberPart = inputString;

        String customDelimiter = findCustomDelimiter(inputString);
        if (customDelimiter != null) {
            delimiterRegex += "|" + Pattern.quote(customDelimiter);     // 기본 구분자 + 커스텀 구분자
            int endIndex = inputString.indexOf("\\n");
            numberPart = inputString.substring(endIndex + 2);
        }

        String[] tokens = numberPart.split(delimiterRegex);

        return 0;
    }

    private String findCustomDelimiter(String inputString) {
        if (inputString.startsWith("//")) {
            int endIndex = inputString.indexOf("\\n");
            if (endIndex > 2) {
                return inputString.substring(2, endIndex);
            }
        }
        return null;
    }
}
