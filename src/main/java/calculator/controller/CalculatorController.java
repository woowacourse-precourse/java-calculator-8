package calculator.controller;

import calculator.model.Expression;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    
    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }
    
    public void run() {
        String input = inputView.readExpression();
        Expression expression = Expression.from(input);
        int result = expression.sum();
        outputView.printResult(result);
    }
}
