package calculator.model;

import java.util.List;

public class StringCalculator {

    /**
     * 문자열 토큰 리스트를 받아 합산한다.
     * - 음수는 예외 발생
     * - 빈 리스트는 0 반환
     */
    public int add(List<String> tokens) {
        if (tokens == null || tokens.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (String token : tokens) {
            int number = parsePositiveInt(token);
            sum += number;
        }
        return sum;
    }

    /**
     * 문자열을 양의 정수로 변환하고 유효성 검증 수행
     */
    private int parsePositiveInt(String token) {
        try {
            int number = Integer.parseInt(token.trim());
            if (number < 0) {
                throw new IllegalArgumentException("[ERROR] 음수는 허용되지 않습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값이 포함되었습니다: " + token);
        }
    }
}