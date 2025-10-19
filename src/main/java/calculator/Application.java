package calculator;

public class Application {
    public static void main(String[] args) {
        InputReader inputReader = new InputReader();
        OutputWriter outputWriter = new OutputWriter();
        Validator validator = new Validator();
        StringParser stringParser = new StringParser(validator);
        Calculator calculator = new Calculator(validator, stringParser);

        try {
            inputReader.printInputMessage();
            String input = inputReader.readInput();

            int result = calculator.calculate(input);

            outputWriter.printResult(result);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
}