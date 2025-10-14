package calculator;

import calculator.domain.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {

    public static void main(final String[] args) {

        final String calculatorInput = InputView.readCalculator();
        final Calculator calculator = new Calculator();
        final double result = calculator.sum(calculatorInput);

        OutputView.printCalculationResult(result);
    }
}
