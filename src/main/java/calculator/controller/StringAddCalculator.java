package calculator.controller;

import calculator.model.Delimiters;
import calculator.model.Expression;
import calculator.model.Numbers;
import calculator.util.Splitter;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class StringAddCalculator {

    private final InputView inputView;
    private final OutputView outputView;

    public StringAddCalculator(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String inputValue = inputView.readLine();
        int result = calculate(inputValue);
        outputView.printResult(result);
    }

    private int calculate(String inputValue) {
        Expression expression = Expression.parse(inputValue);
        Delimiters delimiters = Delimiters.from(expression.getCustomDelimiter());
        List<String> splitNumbers = Splitter.split(expression.getNumberExpression(), delimiters.getPattern());
        Numbers numbers = Numbers.from(splitNumbers);
        return numbers.getSum();
    }
}
