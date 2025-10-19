package calculator.global;

public enum ErrorMessage {

    NONE_INPUT("아무것도 입력하지 않았으셨습니다."),
    INVALID_INPUT("입력 형식이 잘못되었습니다."),
    CUSTOM_DELIMITER_ERROR("커스텀 구분자는 문자(한 글자)여야 합니다."),
    NEGATIVE_INPUT_ERROR("양수만 입력받을 수 있습니다."),
    NOT_NUMBER_ERROR("숫자가 아닌 값은 더할 수 없습니다."),
    OVERR_FLOW_ERROR("가능 계산 결과 범위를 초과했습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
