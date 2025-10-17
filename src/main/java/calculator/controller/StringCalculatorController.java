package calculator.controller;

import calculator.service.CustomDelimiterParser;
import calculator.service.CustomDelimiterParser.ParsedInput;
import calculator.service.InputValidator;
import calculator.service.NumberSeparator;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class StringCalculatorController {

    private final InputValidator inputValidator = new InputValidator();
    private final CustomDelimiterParser delimiterParser = new CustomDelimiterParser();
    private final NumberSeparator numberSeparator = new NumberSeparator();


    public void run() {
        String input = InputView.readLine();

        try {
            inputValidator.validate(input);

            if (input.startsWith("//")) {
                ParsedInput parsed = delimiterParser.parse(input);
                List<Integer> numbers = numberSeparator.separateNumbers(parsed.getBody(), parsed.getDelimiter());
            } else {
                List<Integer> numbers = numberSeparator.separateNumbers(input, null);
            }

        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }
}
