package calculator;

import calculator.controller.CalculatorController;
import calculator.resolver.ParserResolver;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ParserResolver parserResolver = new ParserResolver();
        CalculatorController calculatorController = new CalculatorController(inputView, outputView, parserResolver);
        calculatorController.run();
    }
}
