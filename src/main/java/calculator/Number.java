package calculator;

public class Number {
    private final int value;

    public Number(String value) {
        this.value = parse(value);
    }

    private int parse(String value) {
        try {
            int numberValue = Integer.parseInt(value);
            if (numberValue <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + numberValue);
            }
            return numberValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + value);
        }
    }

    public int addTo(int currentValue) {
        return currentValue + this.value;
    }
}
