package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.domain.Parser;
import calculator.resolver.ParserResolver;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final ParserResolver parserResolver;

    public CalculatorController(InputView inputView, OutputView outputView, ParserResolver parserResolver) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parserResolver = parserResolver;
    }

    public void run(){
        String input = inputView.inputString();

        Parser parser = parserResolver.resolve(input);

        StringCalculator calculator = new StringCalculator(parser);

        int result = calculator.calculate(input);

        outputView.print(result);
    }
}
