package calculator;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = InputReader.readInput();
        List<Integer> numbers = InputParser.parse(input);
        Integer result = Calculator.add(numbers);
        OutputPrinter.printResult(result);
    }
}
