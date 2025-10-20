package calculator.model;

public class Validator {

    public void validate(String input) {
        validateIsContainSpace(input);
    }

    // 문자열 공백 포함 여부 검사
    public void validateIsContainSpace(String input) {
        if (input.contains(" ")) {
            throw new IllegalArgumentException("입력값에 공백은 포함될 수 없습니다.");
        }
    }

}
