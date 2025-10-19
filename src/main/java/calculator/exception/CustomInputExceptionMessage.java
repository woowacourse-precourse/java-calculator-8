package calculator.exception;

public enum CustomInputExceptionMessage {
    CUSTOM_DELIMITER_NOT_SINGLE_CHARACTER("커스텀 구분자는 한 글자여야 합니다."),
    CUSTOM_DELIMITER_DUPLICATE_DEFAULT("커스텀 구분자는 기본 구분자와 중복될 수 없습니다."),
    OPERAND_NOT_NUMBER("피연산자는 숫자여야 합니다."),
    OPERAND_NEGATIVE_NUMBER("피연산자는 양수여야 합니다.");

    private final String message;

    CustomInputExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
