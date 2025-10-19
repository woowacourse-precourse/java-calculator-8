package calculator;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        IoHandler io = new IoHandler();
        Parser parser = new Parser();
        Converter converter = new Converter();
        Calculator calculator = new Calculator();

        String input = io.readInput();
        List<String> tokens = parser.splitTokens(input);
        List<Integer> numbers = converter.convertStringToInt(tokens);
        int result = calculator.calculate(numbers);
        io.printResult(result);
    }
}
