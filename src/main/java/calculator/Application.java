package calculator;

public class Application {

    private static final StringCalculator calculator = new StringCalculator();

    public static void main(String[] args) {

        Interface userInterface = new Interface();

        String input = userInterface.input();
        int calculatedResult = calculator.calculate(input);
        userInterface.output(calculatedResult);
    }
}
