package calculator;

public final class StringCalculator {

    public static int sum(String input) {

        // 빈 문자열 → 0
        if (input.isEmpty()) return 0;
        // 공백-only → 예외
        if (input.trim().isEmpty()) throw new IllegalArgumentException();
        // 기본 구분자 [, : ] 로 분리하여 합산
        String[] tokens = input.split("[,:]");
        int sum = 0;
        for (String t : tokens) {
            // TODO 빈 토큰 검사
            sum += Integer.parseInt(t);
        }
        return sum;
    }

    private StringCalculator() {}
}
