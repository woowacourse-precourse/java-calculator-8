package calculator;

public final class StringCalculator {

    private static final String DEFAULT_DELIMITERS = "[, :]";
    
    private StringCalculator() {
    }

    public static int add(String input) {
        // 빈 문자열 처리
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자 분리
        String[] tokens = input.split(DEFAULT_DELIMITERS);

        return 0;
    }
}
