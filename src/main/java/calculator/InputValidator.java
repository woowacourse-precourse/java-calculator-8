package calculator;

public class InputValidator {
    public void validate(String[] numbers) {
        for (String num : numbers) {
            if (num.isEmpty()) {
                throw new IllegalArgumentException("빈 문자열은 허용되지 않습니다.");
            }
            int value = Integer.parseInt(num);
            if (value < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
        }
    }
}
