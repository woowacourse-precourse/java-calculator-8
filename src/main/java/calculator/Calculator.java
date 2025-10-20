package calculator;

import java.util.List;

public class Calculator {

    private final List<PositiveNumber> numbers;

    public Calculator(List<PositiveNumber> positiveNumberList) {
        this.numbers = positiveNumberList;
    }

    public int calculateSum() {
        int sum = 0;
        for (PositiveNumber positiveNumber : numbers) {
            sum += positiveNumber.getNumber();
        }
        return sum;
    }
}
