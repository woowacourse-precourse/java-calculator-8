package calculator;

public class Application {
    public static void main(String[] args) {
        String input = InputView.readInput();
        int result = Calculator.calculate(input);
        OutputView.printResult(result);
    }
}
