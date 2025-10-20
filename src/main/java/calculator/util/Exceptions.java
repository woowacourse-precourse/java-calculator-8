package calculator.util;

public enum Exceptions {
    CUSTOM_DELIMITER_NOT_ENDS("잘못된 입력입니다. 커스텀 구분자 입력 후 '\\n'을 넣고 다시 시도해주세요."),
    WRONG_CUSTOM_DELIMITER("잘못된 구분자입니다. '//', '\\n', '-', ',', ':' 또는 숫자를 제외한 문자를 입력해주세요."),
    EMPTY_CUSTOM_DELIMITER("커스텀 구분자가 비어있습니다."),
    INVALID_EXPRESSION("유효하지 않은 문자열이 포함되어 있습니다.");

    private final String msg;

    Exceptions(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}