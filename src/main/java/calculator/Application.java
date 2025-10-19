package calculator;

public class Application {
    public static void main(String[] args) {
        Validator validator = new Validator();
        Calculator calculator = new Calculator(validator);
        Input input = new Input();
        Output output = new Output();

        output.print(calculator.calculate(input.readInput()));
    }
}
