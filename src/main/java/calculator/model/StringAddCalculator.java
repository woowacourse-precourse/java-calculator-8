package calculator.model;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMITERS = "[,:]"; // 쉼표 또는 콜론

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자(, :) 기준으로 숫자 문자열 분리
        String[] tokens = input.split(DEFAULT_DELIMITERS, -1); // -1: 빈 토큰도 유지 (검증용)

        // 이후 단계에서 tokens를 정수로 변환하고 합산할 예정
        return 0;
    }
}
