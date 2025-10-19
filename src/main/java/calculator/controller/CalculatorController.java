package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.input.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;
import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class CalculatorController {

    private static final String EMPTY_INPUT = "";

    public void run() {
        String input = readInput();
        double result = calculate(input);
        OutputView.printResult(result);
    }

    private String readInput() {
        InputView.printInputGuide();

        try {
            String input = Console.readLine().trim();
            InputValidator.validateNotNull(input);
            return input;
        } catch (NoSuchElementException e) {
            return EMPTY_INPUT;
        }
    }

    private double calculate(String input){
        StringCalculator calculator = new StringCalculator(input);
        return calculator.sum();
    }
}
