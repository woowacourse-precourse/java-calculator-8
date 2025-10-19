package calculator;

import calculator.service.StringAdditionCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorRunner {

    private final StringAdditionCalculator calculator;

    public CalculatorRunner(StringAdditionCalculator calculator) {
        this.calculator = calculator;
    }

    public void run() {
        String input = InputView.getUserInput();
        String result = calculator.apply(input);
        OutputView.printOutput(result);
    }

}
