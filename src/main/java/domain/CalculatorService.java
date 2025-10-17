package domain;

import dto.CalculatorRequest;
import util.PatternValidator;
import java.util.Arrays;


public class CalculatorService {


    private final Delimiter delimiter;

    public CalculatorService(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public int calculate(CalculatorRequest calculatorRequest) {
        PatternValidator.validate(calculatorRequest); // 입력 형식 검증
        String input = calculatorRequest.getInput(); // dto 에서 getInput
        delimiter.extractNumbers(input);
        return getSum(input);
    }

    private int getSum(String input) {
        return Arrays.stream(delimiter.splitToInts(input))
                .peek(i -> {
                    if (i < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                })
                .sum();
    }
}
