package calculator.model;

import calculator.vo.CalculatorNumber;
import java.util.List;
import java.util.Optional;

public class Calculator {

    private final Delimiter delimiter;

    public Calculator(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public CalculatorNumber sum(String expression) {
        Optional<String> customDelimiter = delimiter.extractCustomDelimiter(expression);
        String calculatorPart = delimiter.extractCalculatePart(expression);

        List<String> operandList = delimiter.split(
                calculatorPart,
                customDelimiter.orElse("")
        );

        return operandList.stream()
                .map(CalculatorNumber::new)
                .reduce(CalculatorNumber::add)
                .orElse(new CalculatorNumber(0));
    }

}
