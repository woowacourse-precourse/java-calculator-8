package calculator;

public class CalculationController {
    private final InputView inputView;
    private final OutputView outputView;
    private final Calculator calculator;

    public CalculationController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.calculator = new Calculator();
    }

    public void run() {
        outputView.printReadyMessage();
        String text = inputView.input();
        int result = calculator.calculate(text);
        outputView.printResultMessage(result);
    }
}
