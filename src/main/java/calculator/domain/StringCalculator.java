package calculator.domain;

import calculator.util.Splitter;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.Arrays;

public class StringCalculator {
    private static final String NUMBER_FORMAT_ERROR_MESSAGE = "구분된 값에 숫자가 아닌 값이 포함되어 있습니다.";
    private static final String NOT_POSITIVE_ERROR_MESSAGE = "양수가 아닌 값이 존재합니다.";
    private static final int DEFAULT_VALUE = 0;

    public void run() {
        int result = sum(InputView.inputValue());
        OutputView.printResult(result);
    }

    public int sum(String inputValue) {
        if (isBlank(inputValue)) {
            return DEFAULT_VALUE;
        }
        int[] numbers = mapToInt(Splitter.splitWithDelimiter(inputValue));
        return Arrays.stream(numbers)
                .sum();
    }

    private int[] mapToInt(String[] values) {
        int[] numbers = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            validateNumberValue(values[i]);
            numbers[i] = Integer.parseInt(values[i]);
            validatePositiveNumber(numbers[i]);
        }
        return numbers;
    }

    private void validateNumberValue(String value) {
        try {
            Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_FORMAT_ERROR_MESSAGE);
        }
    }

    private void validatePositiveNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(NOT_POSITIVE_ERROR_MESSAGE);
        }
    }

    private boolean isBlank(String inputValue) {
        return inputValue == null || inputValue.isEmpty();
    }
}
