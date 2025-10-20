package calculator.error;

public enum ErrorType {
    INPUT_CUSTOM_ERROR("[ERROR]커스텀 구분자를 확인해 주세요."),
    INPUT_DEFAULT_ERROR("[ERROR]구분자를 확인해 주세요."),
    INPUT_CUSTOM_SEPARATOR_SIZE_ERROR("[ERROR]커스텀 구분자는 한개만 입력해주세요."),
    CALCULATOR_NEGATIVE_NUMBER_ERROR("[ERROR]음수는 사용할 수 없습니다"),
    CALCULATOR_OVER_LENGTH_ERROR("[ERROR]계산기의 허용 자리수를 초과하였습니다.");

    private final String message;

    ErrorType(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
