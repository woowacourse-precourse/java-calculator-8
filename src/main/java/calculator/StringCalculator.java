package calculator;

public class StringCalculator {

    public static int calculate(String input) {

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null 입니다.");
        }
        if (input.isEmpty()) {
            return 0;
        }
        return 0;
    }
}