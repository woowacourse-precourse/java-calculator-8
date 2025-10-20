package calculator;

import java.util.List;

public class InputValidator {

    public static void validate(String input, List<String> delimiters) {
        // 입력이 null이면 예외 (실행 자체가 잘못된 호출)
        if (input == null) {
            throw new IllegalArgumentException("입력이 null일 수 없습니다.");
        }

        // 빈 문자열은 계산기에서 0 반환
        if (input.isEmpty()) {
            return;
        }

        if (input.contains(" ")) {
            throw new IllegalArgumentException("공백은 허용되지 않습니다.");
        }

        if (input.matches(".*-\\d+.*")) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }

        if (input.matches("^[^0-9]*$")) {
            throw new IllegalArgumentException("숫자가 하나 이상 포함되어야 합니다.");
        }

        char first = input.charAt(0);
        char last = input.charAt(input.length() - 1);
        if (!Character.isDigit(first)) {
            throw new IllegalArgumentException("입력은 숫자로 시작해야 합니다.");
        }
        if (!Character.isDigit(last)) {
            throw new IllegalArgumentException("입력은 숫자로 끝나야 합니다.");
        }

        for (String d : delimiters) {
            if (input.contains(d + d)) {
                throw new IllegalArgumentException("구분자가 연속으로 사용되었습니다.");
            }
        }
    }
}
