package calculator.domain;

import calculator.divider.InputDivider;
import java.math.BigDecimal;

public class Input {

    private final String origin;
    private final Delimiters delimiters;
    private final Numbers numbers;

    public Input(String origin) {
        this.origin = origin;
        this.delimiters = new Delimiters();
        this.numbers = new Numbers();
        setDelimiters();
        setNumbers();
    }

    public static Input from(String origin) {
        return new Input(origin);
    }

    private void setDelimiters() {
        if (delimiters.isHaveCustomDelimiter(origin)) {
            delimiters.parseCustomDelimiterAndSave(origin);
        }
    }

    private void setNumbers() {
        numbers.addAll(InputDivider.separateByParsers(delimiters, origin));
    }

    public BigDecimal getSumOfNumbers() {
        return numbers.getSum();
    }
}
