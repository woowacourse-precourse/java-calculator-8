package calculator.service;

public class CalculatorService {
    private static String DELIMITER = "[:,]";

    public String inCaseSpecialDelimiter(String line) {
        if (line.startsWith("//")) {
            int idx = line.indexOf("\\n");
            DELIMITER = line.substring(2, idx);
            line = line.substring(idx + 2);
        }

        return line;
    }
}
