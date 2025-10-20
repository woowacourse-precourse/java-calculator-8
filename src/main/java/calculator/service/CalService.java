package calculator.service;

import calculator.domain.Calculator;
import calculator.domain.Numbers;
import calculator.util.StringParser;

public class CalService {
    private StringParser stringParser;
    private Calculator calculator;
    public CalService() {
        stringParser = new StringParser();
        calculator = new Calculator();
    }
    //문자열을 파싱하고 숫자들을 더하는 핵심 로직
    //Controller나 View는 계산 규칙을 몰라도 되게 구현함
    public int calculate(String input) {
        Numbers numbers = stringParser.parse(input.trim());
        return calculator.add(numbers);
    }
}
