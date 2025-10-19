package calculator;

public class Calculator {

    // 덧셈 계산 수행
    public int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        else {
            return Integer.parseInt(input.trim());
        }
    }
}
