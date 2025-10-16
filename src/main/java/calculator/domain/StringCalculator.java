package calculator.domain;

public class StringCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        throw new UnsupportedOperationException("아직 구현되지 않았습니다.");
    }
}
