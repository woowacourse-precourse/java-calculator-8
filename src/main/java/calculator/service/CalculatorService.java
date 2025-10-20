package calculator.service;

import calculator.exception.InvalidNumberException;
import calculator.exception.NegativeNumberException;
import java.util.ArrayList;
import java.util.List;

public class CalculatorService {
    private static final String DEFAULT_DELIMITER = "[:,]";
    private String delimiter = DEFAULT_DELIMITER;


    private String caseOfSpecialDelimiter(String line) {
        delimiter = DEFAULT_DELIMITER;
        if (line.startsWith("//")) {
            int idx = line.indexOf("\\n");
            delimiter = line.substring(2, idx);
            return line.substring(idx + 2);
        }
        return line;
    }

    public List<Integer> splitDelimiter(String line) {
        String normalizedLine = caseOfSpecialDelimiter(line);

        String[] numbers = normalizedLine.split(delimiter);

        return saveNumbers(numbers);
    }

    private List<Integer> saveNumbers(String[] splitNumbers) {
        List<Integer> numbers = new ArrayList<>();

        for (String str : splitNumbers) {
            int number;
            try {
                number = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                throw new InvalidNumberException("숫자만 입력할 수 있습니다.", e);
            }
            if (number < 0) {
                throw new NegativeNumberException("음수는 허용되지 않습니다.");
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
