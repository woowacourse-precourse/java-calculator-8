package calculator;

public class StringCalculator {

    public static int calculate(String input) {

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null 입니다.");
        }
        if (input.isEmpty()) {
            return 0;
        }
        String splitRegex = ",|:";
        String numbersPart = input;

        String[] tokens = numbersPart.split(splitRegex, -1);

        int sum = 0;
        for (String token : tokens) {
            if (token == null || token.trim().isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력: 빈 토큰이 존재합니다.");
            }

            String t = token.trim();
            int num;
            try {
                num = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 숫자 형식: '" + t + "'");
            }

            if (num <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + num);
            }

            sum += num;
        }

        return sum;
    }
}