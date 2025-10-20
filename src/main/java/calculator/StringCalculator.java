package calculator;

public final class StringCalculator {

    private StringCalculator() { }

    public static int add(String input) {
        if (input == null) {
            return 0;
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        // 다음 커밋에서 실제 파싱/계산 추가
        throw new UnsupportedOperationException("Parsing not implemented yet.");
    }
}
