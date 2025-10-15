package calculator.service;

import java.util.ArrayList;
import java.util.List;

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

    public List<Integer> splitDelimiter(String line) {
        line = inCaseSpecialDelimiter(line);

        String[] numbers = line.split(DELIMITER);

        return saveNumbers(numbers);
    }

    public List<Integer> saveNumbers(String[] splitNumbers) {
        List<Integer> numbers = new ArrayList<>();

        for (String str : splitNumbers) {
            int number = Integer.parseInt(str);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
            numbers.add(number);
        }
        return numbers;
    }

}
