package calculator;

public class InputValidator {

    public void validate(String[] numbers) {
        for (String num : numbers) {
            validateNumber(num);
        }
    }

    private void validateNumber(String num) {
        if (num.isEmpty()) {
            throw new IllegalArgumentException("빈 값은 입력할 수 없습니다.");
        }

        if (num.contains(" ") || !num.equals(num.trim())) {
            throw new IllegalArgumentException("숫자 영역에 공백이 포함되어 있습니다.");
        }

        try {
            int value = Integer.parseInt(num);

            if (value <= 0) {
                throw new IllegalArgumentException("양수만 입력 가능합니다.");
            }

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(num + "은 정수가 아닙니다.");
        }
    }
}
