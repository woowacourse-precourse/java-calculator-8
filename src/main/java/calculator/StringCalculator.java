package calculator;

public final class StringCalculator {

    private StringCalculator() {}

    // 구현은 테스트 주도(TDD)로 단계별 완성
    public static int sum(String input) {

        // TODO 테스트 추가 후 구현
        if (input.isEmpty()) return 0;
        if (input.trim().isEmpty()) throw new IllegalArgumentException();
        return 0;
    }
}
