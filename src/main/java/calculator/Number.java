package calculator;

public class Number {
    static final Number ZERO = new Number(0);

    private final int value;

    private Number(int value) {
        this.value = value;
    }

    int intValue() {
        return value;
    }
}
