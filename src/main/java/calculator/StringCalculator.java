package calculator;

/**
 * 문자열 덧셈 계산 로직을 담당하는 클래스
 */
public class StringCalculator {

    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자: 쉼표(,) 또는 콜론(:)
        String[] numbers = input.split(",|:");
        int sum = 0;

        for (String number : numbers) {
            sum += Integer.parseInt(number.trim());
        }

        return sum;
    }
}
