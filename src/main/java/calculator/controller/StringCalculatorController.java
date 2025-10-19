package calculator.controller;

import calculator.service.CustomDelimiterParser;
import calculator.service.CustomDelimiterParser.ParsedInput;
import calculator.service.InputValidator;
import calculator.service.NumberCalculator;
import calculator.service.NumberSeparator;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class StringCalculatorController {

    private final InputValidator inputValidator = new InputValidator();
    private final CustomDelimiterParser delimiterParser = new CustomDelimiterParser();
    private final NumberSeparator numberSeparator = new NumberSeparator();
    private final NumberCalculator calculator = new NumberCalculator();

    public void run() {
        String input = InputView.readLine();

        try {
            if (input == null || input.isBlank()) {
                OutputView.printResult(0);
                return;
            }

            inputValidator.validate(input);

            int result;
            if (input.startsWith("//")) {
                ParsedInput parsed = delimiterParser.parse(input);
                List<Integer> numbers = numberSeparator.separateNumbers(parsed.getBody(), parsed.getDelimiter());
                result = calculator.sum(numbers);
            } else {
                List<Integer> numbers = numberSeparator.separateNumbers(input, null);
                result = calculator.sum(numbers);
            }

            OutputView.printResult(result);

        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
            throw e;
        }
    }
}
