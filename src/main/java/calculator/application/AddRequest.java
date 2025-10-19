package calculator.application;

public final class AddRequest {
    private final String expression;

    public AddRequest(String expression) {
        this.expression = expression;
    }

    public String expression() {
        return expression;
    }
}
