package calculator;

public class Separator {
    private final char value;

    public Separator(char value) {
        this.value = value;
    }

    public static Separator of(char value) {
        return new Separator(value);
    }
}
