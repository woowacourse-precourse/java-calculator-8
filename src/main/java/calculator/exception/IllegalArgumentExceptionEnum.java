package calculator.exception;

public enum IllegalArgumentExceptionEnum {
    DIGIT_NOT_ALLOWD("구분자에는 숫자가 올 수 없습니다."),
    INVALID_LENGTH("구분자의 길이는 1이어야 합니다."),

    INVALID_CHARACTER("혀용되지 않은 문자가 있습니다."),
    OUT_OF_RANGE("토큰의 크기가 표현 범위가 아닙니다."),
    NUMBER_OVERFLOW("결과가 표현 범위를 넘었습니다."),
    EMPTY_TOKEN("토큰의 길이가 0입니다.");


    private final String message;

    IllegalArgumentExceptionEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
