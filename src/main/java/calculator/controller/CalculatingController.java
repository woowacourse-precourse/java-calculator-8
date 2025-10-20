package calculator.controller;

import calculator.view.InputView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatingController {
    private final InputView inputView;
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\n(.*)");

    public CalculatingController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        String input = inputView.inputValue();
        String delimiterRegex = ",|:";

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1); // 그룹 1: 구분자
            input = matcher.group(2);         // 그룹 2: 숫자 문자열

            delimiterRegex += "|" + Pattern.quote(customDelimiter);
        }

        String[] tokens = input.split(delimiterRegex);
        long sum = 0L;

        for (String token : tokens) {
            sum += Long.parseLong(token);
        }
    }
}


