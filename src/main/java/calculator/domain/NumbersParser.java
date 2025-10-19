package calculator.domain;

import calculator.exception.ErrorCode;
import java.util.Arrays;
import java.util.List;

public abstract class NumbersParser {

    private final String delimiter;
    private final String numbers;

    public NumbersParser(String delimiter, String numbers) {
        this.delimiter = delimiter;
        this.numbers = numbers;
    }

    public Numbers parseNumbers() {
        try {
            String[] split = numbers.split(delimiter);
            List<Integer> numberList = Arrays.stream(split)
                    .map(Integer::parseInt)
                    .toList();
            return new Numbers(numberList);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorCode.INVALID_INPUT.getMessage());
        }
    }
}
