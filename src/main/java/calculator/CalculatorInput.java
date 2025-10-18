package calculator;

public class CalculatorInput {

    private final String value;

    public CalculatorInput(String value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value.isEmpty();
    }
}
