package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatingController {
    private final InputView inputView;
    private final OutputView outputView;
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\\\\n(.*)");

    public CalculatingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String input = inputView.inputValue();
        String delimiterRegex = ",|:";

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            input = matcher.group(2);

            delimiterRegex += "|" + Pattern.quote(customDelimiter);
        }

        String[] tokens = input.split(delimiterRegex);
        long sum = 0L;

        if (tokens.length > 1) {
            for (String token : tokens) {
                sum += Long.parseLong(token);
            }
        }

        outputView.printResult(sum);
    }
}


