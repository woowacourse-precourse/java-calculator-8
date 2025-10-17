package calculator;

import calculator.service.Adder;
import calculator.service.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Adder adder = new Adder();
        Parser parser = new Parser();

        Calculator calculator = new Calculator(inputView, outputView, adder, parser);
        calculator.run();
    }
}
