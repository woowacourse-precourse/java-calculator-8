package calculator.service;

import calculator.divider.InputDivider;
import calculator.domain.Delimiters;
import calculator.domain.Input;
import calculator.domain.Numbers;
import java.math.BigDecimal;
import java.util.List;

public class CalculatorService {

    private final Input input;
    private final Delimiters delimiters;
    private final Numbers numbers;

    public CalculatorService(String origin) {
        this.input = new Input(origin);
        this.delimiters = new Delimiters();
        this.numbers = new Numbers();
    }

    public BigDecimal getSumOfNumbers() {
        return numbers.getSum();
    }

    public void saveCustomDelimiters() {
        if (delimiters.isValidCustomDelimiter(input.getValue())) {
            delimiters.parseCustomDelimiterAndSave(input.getValue());
        }
    }

    public void saveNumbers() {
        List<String> parsedNumbers = InputDivider.divideByParsers(delimiters, input.getValue());
        numbers.setValue(parsedNumbers);
    }

    public boolean isHaveCustomDelimiter() {
        return delimiters.isHaveCustomerDelimiter();
    }

    public void updateInput() {
        input.updateValue();
    }
}
