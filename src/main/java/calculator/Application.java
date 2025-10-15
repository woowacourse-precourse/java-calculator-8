package calculator;

import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;
import calculator.io.Input;
import calculator.io.Output;
import calculator.service.StringCalculator;
import calculator.view.Prompt;

public class Application {
    public static void main(String[] args) {
        Input in = new ConsoleInput();
        Output out = new ConsoleOutput();
        StringCalculator calculator = new StringCalculator();
        AppRunner runner = new AppRunner(in, out, calculator, Prompt.PROMPT);
        runner.run();
    }
}
