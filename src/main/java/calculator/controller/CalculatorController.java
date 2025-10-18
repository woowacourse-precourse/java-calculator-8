package calculator.controller;
import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.model.StringCalculator;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final StringCalculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, StringCalculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        try {
            String input = inputView.readInput();
            int result = calculator.add(input);
            outputView.printResult(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
