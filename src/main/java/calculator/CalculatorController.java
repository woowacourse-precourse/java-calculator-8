package calculator;

public class CalculatorController {
    private final Calculator calculator;
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(Calculator calculator, InputView inputView, OutputView outputView) {
        this.calculator = calculator;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String inputExpression = readExpression();
        
        Integer result = calculator.operate(inputExpression);
        outputView.printResult(result);
    }

    private String readExpression() {
        outputView.requestExpression();
        return inputView.readLine();
    }
}
