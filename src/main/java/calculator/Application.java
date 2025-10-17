package calculator;

import calculator.ui.ConsoleInputView;
import calculator.ui.ConsoleOutputView;

public class Application {
    public static void main(String[] args) {
        CalculatorApp calculatorApp = new CalculatorApp(
                new ConsoleInputView(),
                new ConsoleOutputView(),
                new DelimiterStringParser());
        calculatorApp.run();
    }
}
