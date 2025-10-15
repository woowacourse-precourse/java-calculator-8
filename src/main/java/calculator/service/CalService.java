package calculator.service;

import calculator.domain.Calculator;
import calculator.util.StringParser;
import java.util.List;

public class CalService {
    private StringParser stringParser;
    private Calculator calculator;
    public CalService() {
        stringParser = new StringParser();
    }

    //문자열을 파싱하고 숫자들을 더하는 핵심 로직
    //Controller나 View는 계산 규칙을 몰라도 되게 구현함
    public int calculate(String input) {
        List<Integer> numbers = stringParser.parse(input);
        return calculator.add(numbers);
    }
}
