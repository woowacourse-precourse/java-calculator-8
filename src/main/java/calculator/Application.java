package calculator;

import calculator.controller.CalculatorApp;
import calculator.parser.DelimiterStringParser;
import calculator.view.ConsoleInputView;
import calculator.view.ConsoleOutputView;

public class Application {
    public static void main(String[] args) {
        CalculatorApp calculatorApp = new CalculatorApp(
                new ConsoleInputView(),
                new ConsoleOutputView(),
                new DelimiterStringParser());
        calculatorApp.run();
    }
}
