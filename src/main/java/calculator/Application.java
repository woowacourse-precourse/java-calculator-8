package calculator;

import static calculator.Calculator.calculate;
import static calculator.InputView.inputLine;
import static calculator.OutputView.outputLine;
import static calculator.Parser.findCustomDelimiter;
import static calculator.Parser.splitToNumbers;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = inputLine();
        String customDelimiter = findCustomDelimiter(input);

        int[] numbers = splitToNumbers(input, customDelimiter);
        outputLine(calculate(numbers));
    }


}
