package calculator;

import calculator.service.Adder;
import calculator.service.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class Calculator {
    private final InputView inputView;
    private final OutputView outputView;
    private final Adder adder;
    private final Parser parser;

    public Calculator(InputView inputView, OutputView outputView, Adder adder, Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.adder = adder;
        this.parser = parser;
    }

    public void run() {
        String input = inputView.getInputString();
        List<Double> numList = parser.parseString(input);
        double result = adder.add(numList);
        outputView.printResult(result);
    }
}
