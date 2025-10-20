package calculator.exception;

public enum CustomException {

    INVALID_INPUT("잘못된 입력 형식입니다. 커스텀 구분자는 //...\\n 형태여야 하며, 숫자 구간에는 숫자와 , : 만 허용됩니다.");

    private final String message;

    CustomException(String message) {
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
