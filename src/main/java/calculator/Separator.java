package calculator;

public class Separator {
    private final char value;

    public Separator(char value) {
        validate(value);
        this.value = value;
    }

    public static Separator of(char value) {
        return new Separator(value);
    }

    private void validate(char value) {
        if (Character.isDigit(value)) {
            throw new IllegalArgumentException("숫자는 구분자가 될 수 없습니다.");
        }
    }
}
