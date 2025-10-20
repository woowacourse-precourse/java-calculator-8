package calculator;

import calculator.model.Calculator;
import calculator.model.Separator;
import calculator.model.Validator;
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
