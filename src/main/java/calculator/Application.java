package calculator;

public class Application {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Input input = new Input();

        calculator.calculate(input.readInput());
    }
}
