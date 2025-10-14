package calculator.domain;

import calculator.divider.InputDivider;

public class Input {

    private final Delimiters delimiters;
    private final Numbers numbers;

    public Input() {
        this.delimiters = new Delimiters();
        this.numbers = new Numbers();
    }

    public void setDelimiters(String origin) {
        if (delimiters.isHaveCustomDelimiter(origin)) {
            delimiters.addCustomDelimiter(origin);
        }
    }

    public void setNumbers(String origin) {
        numbers.addAll(InputDivider.separateByParsers(delimiters, origin));
    }

    public Integer getSumOfNumbers() {
        return numbers.getSum();
    }
}
