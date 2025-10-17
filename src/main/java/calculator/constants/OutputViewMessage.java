package calculator.constants;

public enum OutputViewMessage {
    ADD_INFO_GUIDANCE("덧셈할 문자열을 입력해 주세요."),
    RESULT_INFO_GUIDANCE("결과 : %s");

    private final String message;

    OutputViewMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
