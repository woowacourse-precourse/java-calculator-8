package calculator.interfaces.adapter.outbound;

public enum OutputMessages {
    CALCULATOR_PROMPT_HEADER("덧셈할 문자열을 입력해 주세요.");
    private final String message;

    OutputMessages(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
