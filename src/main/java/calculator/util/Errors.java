package calculator.util;

public enum Errors {
    ERROR_INVALID_NUMBER("잘못된 형식의 숫자가 포함되어 있습니다."),
    ERROR_NEGATIVE_NUMBER("음수는 입력할 수 없습니다."),
    ERROR_CUSTOM_DELIMITER_LENGTH("커스텀 구분자는 한 글자여야 합니다.");

    private final String message;

    Errors(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
