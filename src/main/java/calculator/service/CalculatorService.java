package calculator.service;

import java.util.ArrayList;
import java.util.List;

public class CalculatorService {
    private static final String DEFAULT_DELIMITER = "[:,]";
    private static String DELIMITER = DEFAULT_DELIMITER;


    public String caseOfSpecialDelimiter(String line) {
        if (line.startsWith("//")) {
            int idx = line.indexOf("\\n");
            DELIMITER = line.substring(2, idx);
            line = line.substring(idx + 2);
        }

        return line;
    }

    public List<Integer> splitDelimiter(String line) {
        line = caseOfSpecialDelimiter(line);

        String[] numbers = line.split(DELIMITER);

        return saveNumbers(numbers);
    }

    public List<Integer> saveNumbers(String[] splitNumbers) {
        List<Integer> numbers = new ArrayList<>();

        for (String str : splitNumbers) {
            int number;
            try {
                number = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력할 수 있습니다.");
            }
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
            numbers.add(number);
        }
        return numbers;
    }

    public int calculateSum(List<Integer> numbers) {
        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }
        return sum;
    }
}
