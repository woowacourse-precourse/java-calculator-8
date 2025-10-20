package calculator;

import calculator.controller.CalculatorController;
import calculator.domain.DelimiterParser;
import calculator.domain.NumberValidator;
import calculator.domain.SplitNumbers;
import calculator.service.DigitSum;
import calculator.service.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        DelimiterParser delimiterParser = new DelimiterParser();
        NumberValidator numberValidator = new NumberValidator();
        SplitNumbers splitNumbers = new SplitNumbers();
        DigitSum stringCalculator = new StringCalculator(delimiterParser, numberValidator, splitNumbers);

        InputView input = new InputView();
        OutputView output = new OutputView();

        CalculatorController controller = new CalculatorController(input, output, stringCalculator);

        controller.run();
    }
}
