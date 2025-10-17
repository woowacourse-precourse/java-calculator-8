package calculator;

public class Application {
    public static void main(String[] args) throws IllegalArgumentException {
        String input = InputReader.readInput();
        int result = Calculator.calculate(InputParser.parse(input));
        OutputPrinter.printResult(result);
    }
}
