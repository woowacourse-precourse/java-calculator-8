package calculator;

import calculator.userInterface.Interface;

public class Application {

    private static final StringCalculator calculator = new StringCalculator();

    public static void main(String[] args) {

        String input = Interface.input();

        int calculatedResult = calculator.calculate(input);

        Interface.output(calculatedResult);
    }
}
