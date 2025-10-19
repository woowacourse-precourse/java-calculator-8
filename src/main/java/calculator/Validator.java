package calculator;

public class Validator {
    public void validateNull(String userInput) {
        if (userInput == null) {
            throw new IllegalArgumentException("null은 입력할 수 없습니다.");
        }
    }

    public void validateCustom(String custom) {
        if (custom.length() > 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 자리의 문자를 입력해주세요.");
        }
        if (custom.equals(":") || custom.equals(",")) {
            throw new IllegalArgumentException("기본 구분자 이외의 문자를 커스텀 구분자로 지정해 주세요.");
        }
        if (custom.isBlank() || custom.equals(" ")) {
            throw new IllegalArgumentException("커스텀 구분자를 지정해 주세요. 빈 칸은 지정할 수 없습니다.");
        }
        if (custom.matches("[0-9]")) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 사용할 수 없습니다. 다시 입력해 주세요.");
        }
    }

    public void validateNumber(String part) {
        if (!part.matches("[0-9]+")) {
            throw new IllegalArgumentException("입력하신 [" + part + "] 은(는) 양의 정수가 아닙니다. 다시 입력해 주세요.");
        }
    }

    public void validatePositive(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("입력하신 [" + n + "] 은(는) 양의 정수가 아닙니다. 다시 입력해 주세요.");
        }
    }
}
