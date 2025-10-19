package calculator;

public class Application {
    public static void main(String[] args) {
        String input = ConsoleView.readExpression();
        int sum = StringCalculator.calculate(input);
        ConsoleView.printResult(sum);
    }
}
