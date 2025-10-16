package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Calculator calculator = new Calculator(
            new Validator(), new InputView(), new OutputView(), new NumberParser()
        );
        calculator.run();
    }
}
