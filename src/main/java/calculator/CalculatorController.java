package calculator;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String inputExpression = readExpression();
    }

    private String readExpression() {
        outputView.requestExpression();
        return inputView.readLine();
    }
}
