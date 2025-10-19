package calculator;

public class Application {
    public static void main(String[] args) {
        String input = InputView.readInput();
        int result = StringCalculator.calculate(input);
        OutputView.printResult(result);
    }
}