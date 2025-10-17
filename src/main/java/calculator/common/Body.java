package calculator.common;

public final class Body {
    private final String value;

    public Body(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    public boolean isBlank() {
        return value == null || value.isBlank();
    }
}
