package calculator.domain;

import calculator.divider.InputDivider;

public class Input {

    private final String origin;
    private final Delimiters delimiters;
    private final Numbers numbers;

    public Input(String origin) {
        this.origin = origin;
        this.delimiters = new Delimiters();
        this.numbers = new Numbers();
    }

    public static Input from(String origin) {
        return new Input(origin);
    }

    public void setDelimiters() {
        if (delimiters.isHaveCustomDelimiter(origin)) {
            delimiters.addCustomDelimiter(origin.substring(2, 3));
        }
    }

    public void setNumbers() {
        numbers.addAll(InputDivider.separateByParsers(delimiters, origin));
    }

    public Integer getSumOfNumbers() {
        return numbers.getSum();
    }
}
