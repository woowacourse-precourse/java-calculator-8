package calculator.exception;

public enum ErrorMessage {
    INVALID_INPUT_FORMAT("입력이 올바르지 않습니다."),
    NOT_NUMBER_ERROR("숫자가 아닌 값이 있습니다."),
    NOT_POSITIVE_NUMBER("양수가 아닌 값이 있습니다.");

    private final String message;

    ErrorMessage(String message){
        this.message=message;
    }

    public String getMessage(){
        return message;
    }
}



