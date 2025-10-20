package calculator;

public class Application {
    public static void main(String[] args) {
        Validator validator = new Validator();
        Calculator calculator = new Calculator();
        StringProcessor stringProcessor = new StringProcessor(validator, calculator);
        Input input = new Input();
        Output output = new Output();

        output.print(stringProcessor.process(input.readInput()));
    }
}
