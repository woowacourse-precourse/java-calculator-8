package calculator;

import calculator.service.Calculator;
import calculator.service.Separator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        CalculatorController calculatorController = new CalculatorController(
                new InputView(),
                new OutputView(),
                new Separator(new Validator()),
                new Calculator());
        calculatorController.start();
    }
}
