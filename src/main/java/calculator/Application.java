package calculator;


import calculator.io.ConsoleInputHandler;
import calculator.io.ConsoleOutputHandler;
import calculator.io.InputHandler;
import calculator.io.OutputHandler;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new ConsoleInputHandler();
        OutputHandler outputHandler = new ConsoleOutputHandler();
        StringCalculator calculator = new StringCalculator(inputHandler, outputHandler);

        try {
            calculator.run();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
    }

}
