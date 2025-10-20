package calculator.error;

public enum ErrorType {
    INPUT_CUSTOM_ERROR("커스텀 구분자를 확인해 주세요"),
    INPUT_DEFAULT_ERROR("구분자를 확인해 주세요."),
    CALCULATOR_OVER_LENGTH_ERROR("계산기의 허용 자리수를 초과하였습니다.");

    private final String message;

    ErrorType(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
