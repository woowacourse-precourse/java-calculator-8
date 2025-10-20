package calculator.exception;

public class IllegalArgumentException extends java.lang.IllegalArgumentException {

    /**
     * 지정된 상세 메시지를 사용하여 새로운 InvalidInputException을 생성합니다.
     *
     * @param message 예외에 대한 상세 메시지
     */
    public IllegalArgumentException(String message) {
        super(message);
    }

    /**
     * 지정된 상세 메시지와 원인을 사용하여 새로운 InvalidInputException을 생성합니다.
     *
     * @param message 예외에 대한 상세 메시지
     * @param cause   예외의 원인
     */
    public IllegalArgumentException(String message, Throwable cause) {
        super(message, cause);
    }
}