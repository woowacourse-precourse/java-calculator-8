package calculator.utils;

public class InputValidator {

    private static final String VALIDATION_REGEX= "^(//.+\\\\n[0-9,:\\n]+|[0-9,:\\n]+)$";

    /**
     * 에러가 많지 않은 관계로 별도로 ENUM 관리는 하지 않았습니다.
     */
    public void validateInput(String input) {
        if (input == null || input.isBlank() || !input.matches(VALIDATION_REGEX)) {
            throw new IllegalArgumentException("잘못된 입력 형식입니다. 커스텀 구분자는 //...\\n 형태여야 하며, 숫자 구간에는 숫자와 , : 만 허용됩니다.");
        }
    }
}
