package calculator;

public class CalculatorResult {

    private final String value;

    public CalculatorResult(String value) {
        this.value = value;
    }

    public static CalculatorResult of(String value) {
        return new CalculatorResult(value);
    }

    public String getValue() {
        return value;
    }
}
