package calculator;

import config.CalculateConfig;
import io.ConsoleInputHandler;
import io.ConsoleOutputHandler;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        DigitSum digitSum = new StringCalculator();

        CalculateConfig calculateConfig = new CalculateConfig(
                new ConsoleInputHandler(digitSum),
                new ConsoleOutputHandler()
        );

        Calculator calculator = new Calculator(calculateConfig);
        calculator.run();
    }
}
