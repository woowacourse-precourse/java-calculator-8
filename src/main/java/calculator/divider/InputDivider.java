package calculator.divider;

import calculator.domain.Delimiters;
import calculator.domain.Numbers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    private final Delimiters delimiters;
    private final Numbers numbers;

    public InputDivider() {
        this.delimiters = new Delimiters();
        this.numbers = new Numbers();
    }

    public void setDelimiters(String input) {
        if (delimiters.isHaveCustomDelimiter(input)) {
            delimiters.addCustomDelimiter(input);
        }
    }

    public void setNumbers(String input) {
        numbers.addAll(separateByParsers(input));
    }

    public List<Integer> separateByParsers(String origin) {
        String parsingTarget = divideIfCustomParserExist(origin);
        List<Integer> result = new ArrayList<>();
        String separator = delimiters.buildSeparator();
        List<String> resultAfterSeparate = Arrays.stream(parsingTarget.split(separator)).toList();
        for (String eachResult : resultAfterSeparate) {
            result.add(extractNumber(eachResult));
        }
        return result;
    }

    public Numbers getNumbers() {
        return numbers;
    }

    private String divideIfCustomParserExist(String origin) {
        if (delimiters.isHaveCustomerDelimiter()) {
            return origin.substring(5);
        }
        return origin;
    }

    private Integer extractNumber(String numberToSwitch) {
        int number;
        try {
            number = Integer.parseInt(numberToSwitch);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력값 입니다.");
        }
        if (number < 0) {
            throw new IllegalArgumentException("음수가 입력될 수 없습니다.");
        }
        return number;
    }
}
