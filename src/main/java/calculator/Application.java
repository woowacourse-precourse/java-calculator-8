package calculator;

public class Application {
    public static void main(String[] args) {
        Input input = new Input();
        String rawInput = input.readInput();


        Validator validator = new Validator();
        String[] tokens = validator.validInput(rawInput);

        Parser parser = new Parser();
        int[] numbers = parser.parse(tokens);

        Calculator calculator = new Calculator();
        int result = calculator.sum(numbers);
        System.out.println("결과 : " + result);
    }
}
