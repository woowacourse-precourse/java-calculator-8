package calculator.service;

public class StringCalculator {
    public int add(String input) {

        if (input == null || input.isEmpty()) {
            return 0;
        }

        if (input.trim().isEmpty()) {
            return 0;
        }

        return 1; // 공백이 아닌 상황에서 체크
    }
}
