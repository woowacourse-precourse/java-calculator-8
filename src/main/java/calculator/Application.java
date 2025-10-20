package calculator;

import calculator.controller.StringCalculator;
import calculator.domain.calculate.Adder;
import calculator.domain.calculate.Calculable;
import calculator.domain.parse.DelimiterParser;
import calculator.domain.parse.NumberParser;
import calculator.view.AdderInputHandler;
import calculator.view.InputHandler;
import calculator.view.OutputHandler;

public class Application {
    public static void main(String[] args) {

        InputHandler inputHandler = new AdderInputHandler();
        DelimiterParser delimiterParser = new DelimiterParser();
        NumberParser numberParser = new NumberParser();
        Calculable calculable = new Adder();
        OutputHandler outputHandler = new OutputHandler();

        StringCalculator stringCalculator = new StringCalculator(
                inputHandler,
                delimiterParser,
                numberParser,
                calculable,
                outputHandler
        );

        stringCalculator.run();
    }
}
