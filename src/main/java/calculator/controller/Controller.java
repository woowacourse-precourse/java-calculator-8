package calculator.controller;

import calculator.model.StringCalculator;
import calculator.view.InputView;
import calculator.view.ResultView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Controller {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.+)\\\\n(.+)$", Pattern.DOTALL);

    private final StringCalculator calculator;

    public Controller(StringCalculator calculator) {
        this.calculator = calculator;
    }

    public void run() {
        String input = InputView.readInput();
        long result = calculateFromInput(input);
        ResultView.printResult(result);
    }

    private long calculateFromInput(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String expression = matcher.group(2);
            System.out.println(expression);
            System.out.println(customDelimiter);
            return calculator.calculate(expression, customDelimiter);
        }
        return calculator.calculate(input, null);
    }
}
