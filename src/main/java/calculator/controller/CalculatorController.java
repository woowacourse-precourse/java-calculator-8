package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.input.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;
import camp.nextstep.edu.missionutils.Console;

public class CalculatorController {

    public void run() {
        InputView.printInputGuide();

        String input = Console.readLine().trim();
        InputValidator.validateNotNull(input);

        StringCalculator calculator = new StringCalculator(input);
        double result = calculator.sum();

        OutputView.printResult(result);
    }
}
