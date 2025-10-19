package calculator.interfaces.adapter.outbound;

public enum ErrorMessages {
    POSITIVE_ERROR("[ERROR] 양수만 입력 부탁드립니다"),
    DELIMITER_ERROR("[ERROR] 커스텀 구분자, 기본구분자가 아닌 다른 구분자가 입력되었습니다"),
    CUSTOM_DELIMITER_CHARACTER_ERROR("[ERROR] 커스텀 구분자는 문자로만 구성되어있습니다"),;
    private final String message;


    ErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
