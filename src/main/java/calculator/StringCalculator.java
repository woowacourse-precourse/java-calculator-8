package calculator;

public class StringCalculator {
    public int add(String text) {
        // null이거나 빈 문자열인지 확인하자.
        if (text == null || text.isEmpty()) {
            return 0;
        }

        // 문자열을 숫자로 변환하여 반환.
        return Integer.parseInt(text);
    }
}
