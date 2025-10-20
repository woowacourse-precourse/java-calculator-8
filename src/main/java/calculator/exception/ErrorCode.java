package calculator.exception;

public enum ErrorCode {
    EMPTY_INPUT("숫자입력이 있어야합니다."),
    NULL_CALCULATOR("계산기 인스턴스가 존재하지 않습니다."),
    INVALID_SEPARATOR("잘못된 구분자입니다."),
    BLANK_SEPARATOR("구분자가 공백입니다."),
    NEGATIVE_NUMBER("음수는 허용되지 않습니다."),
    INVALID_NUMBER("1번 또는 2번 선택만 할수 있습니다.");
    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String takeMessage() {
        return message;
    }
}