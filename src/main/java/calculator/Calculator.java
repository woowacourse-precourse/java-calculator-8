package calculator;

public class Calculator {
    private final DelimiterProcessor delimiterProcessor;
    private final StringParser stringParser;

    public Calculator() {
        this.delimiterProcessor = new DelimiterProcessor();
        this.stringParser = new StringParser();
    }

    public int run(String input) {
        String processedInput = delimiterProcessor.process(input);
        int[] intNumbers = stringParser.parse(processedInput);

        return sumNumbers(intNumbers);
    }

    private int sumNumbers(int[] intNumbers) {
        int sum = 0;

        for (int number : intNumbers) {
            try {
                sum = Math.addExact(sum, number);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException(ExceptionMessage.SUM_OVERFLOW);
            }
        }

        return sum;
    }
}
