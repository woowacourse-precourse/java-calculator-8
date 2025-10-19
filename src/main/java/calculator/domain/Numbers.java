package calculator.domain;

import calculator.exception.ExceptionMessage;
import calculator.exception.IllegalNumberException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Numbers {

    private List<BigDecimal> value;

    public Numbers() {
        this.value = new ArrayList<>();
    }

    public void setValue(List<String> parsedNumbers) {
        List<BigDecimal> numbers = parsedNumbers.stream()
                .map(this::extractNumber)
                .toList();
        addAll(numbers);
    }

    public void addAll(List<BigDecimal> numbers) {
        value.addAll(numbers);
    }

    public BigDecimal getSum() {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal number : value) {
            result = result.add(number);
        }
        return result;
    }

    public List<BigDecimal> getValue() {
        return value;
    }

    private BigDecimal extractNumber(String numberToSwitch) {
        BigDecimal number;
        if (numberToSwitch.isEmpty()) {
            numberToSwitch = BigDecimal.ZERO.toString();
        }
        try {
            number = new BigDecimal(numberToSwitch);
        } catch (NumberFormatException e) {
            throw new IllegalNumberException(ExceptionMessage.WRONG_NUMBER_INPUT);
        }
        if (number.compareTo(new BigDecimal(0)) < 0) {
            throw new IllegalNumberException(ExceptionMessage.NEGATIVE_NUMBER_NOT_ALLOWED);
        }
        return number;
    }
}
