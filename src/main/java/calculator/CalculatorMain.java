package calculator;

public class CalculatorMain {

    private final ConsoleInputReader consoleInputReader;
    private final InputStringParser inputStringParser;
    private final Calculator calculator;
    private final ConsoleOutputWriter consoleOutputWriter;

    public CalculatorMain() {
        consoleInputReader = new ConsoleInputReader();
        inputStringParser = new InputStringParser();
        calculator = new Calculator();
        consoleOutputWriter = new ConsoleOutputWriter();
    }

    public void run() {

        String rawInput = consoleInputReader.read();
        PositiveNumbers positiveNumbers = inputStringParser.parse(rawInput);
        CalculatorResult result = calculator.sum(positiveNumbers);
        consoleOutputWriter.print(result);
    }
}
