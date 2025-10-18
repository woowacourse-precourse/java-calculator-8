package calculator.service;

public class CalculatorService {
    public int calculate(String inputString) {
        if (inputString == null || inputString.isBlank()) {
            return 0;
        }

        String customDelimiter = findCustomDelimiter(inputString);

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
