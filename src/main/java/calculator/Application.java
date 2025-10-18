package calculator;

public class Application {
    public static void main(String[] args) {
        String input = InputString.inputString();

        Calculator calculator = new Calculator();
        int sum = calculator.add(input);

        Result.result(sum);
    }
}
