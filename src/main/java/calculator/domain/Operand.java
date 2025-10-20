package calculator.domain;

public record Operand(
        int value
) {

    public Operand {
        validate(value);
    }

    private void validate(int value) {
        if (value < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static Operand from(String operandStr) {
        int value = Integer.parseInt(operandStr);
        return new Operand(value);
    }
}
