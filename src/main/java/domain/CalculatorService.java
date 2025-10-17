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

        if (input.startsWith("//")) {
            delimiter.updateValue(input.substring(2, 3));
            String numPart = input.substring(5);
            return getSum(numPart);
        }

        return getSum(input);
    }

    private int getSum(String numPart) {
        return Arrays.stream(delimiter.splitToInts(numPart))
                .sum();
    }
}
