package calculator.controller;

import calculator.converter.IntegerConverter;
import calculator.dto.Delimiters;
import calculator.operator.SumOperator;
import calculator.parser.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class CalculatorController {
    private final Delimiters delimiters;
    private final IntegerConverter converter;
    private final SumOperator operator;

    public CalculatorController() {
        this.delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        this.converter = new IntegerConverter();
        this.operator = new SumOperator();
    }

    public void run() {
        String input = InputView.input();

        Parser parser = Parser.of(input);
        String[] parsed = parser.parse(delimiters, input);

        List<Integer> numbers = converter.getNumbers(parsed);
        int answer = operator.sum(numbers);

        OutputView.printResult(answer);
    }
}
