package calculator;

public class Application {
    public static void main(String[] args) {
        final ApplicationInputReader inputReader = new ApplicationInputReader();
        final ApplicationOutputWriter outputWriter = new ApplicationOutputWriter();
        final DelimitedStringCalculator calculator = getCalculator();

        outputWriter.writeInputMessage();
        final String input = inputReader.read();

        final long result = calculator.calculate(input);

        outputWriter.writeResultMessage(result);
    }

    private static DelimitedStringCalculator getCalculator() {
        final Calculator calculator = new Calculator();
        final StringCalculator stringCalculator = new StringCalculator(calculator);

        final DelimiterExtractor extractor = new DelimiterExtractor();

        final StringSplitter splitter = new StringSplitter();
        final DelimiterSplitter delimiterSplitter = new DelimiterSplitter(splitter);

        return new DelimitedStringCalculator(stringCalculator, extractor, delimiterSplitter);
    }
}
