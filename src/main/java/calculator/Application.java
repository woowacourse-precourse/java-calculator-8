package calculator;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Calculator calculator = new Calculator();
        CalculatorController controller = new CalculatorController(calculator, inputView, outputView);
        controller.run();
    }
}
