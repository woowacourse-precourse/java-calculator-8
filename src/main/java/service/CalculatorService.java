package service;

import domain.Delimiter;
import dto.CalculatorRequest;
import util.PatternValidator;
import view.ConsoleOutput;

import java.util.Arrays;
import java.util.regex.Pattern;

public class CalculatorService {


    private final Delimiter delimiter;

    public CalculatorService(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public int calculate(CalculatorRequest calculatorRequest) {

        PatternValidator.validate(calculatorRequest); // 입력 형식 검증
        String input = calculatorRequest.getInput();

        if (input.startsWith("//")) {
            String numPart = input.substring(5);
            return Arrays.stream(delimiter.splitToInts(numPart))
                    .sum();
        }
        delimiter.updateValue(input.substring(2, 3));
        return Arrays.stream(delimiter.splitToInts(input))
                .sum();
    }
}
