package calculator.controller;

import calculator.domain.Calculator;
import calculator.domain.Parser;
import calculator.factory.ParserFactory;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run(){
        String input = inputView.inputString();

        Parser parser = ParserFactory.generateParser(input);

        Calculator calculator = new Calculator(parser);

        int result = calculator.calculate(input);

        outputView.print(result);
    }
}
