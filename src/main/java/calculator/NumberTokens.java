package calculator;
// 원본 클래스는 calculator 패키지에 속해 있습니다.

final class NumberTokens{
    // 입력받은 숫자 문자열들의 배열을 저장합니다.
    private final String[] tokens;

    // 생성자: 숫자 문자열 배열을 받아 내부에 저장합니다.
    NumberTokens(String[] tokens) {
        this.tokens = tokens;
    }

    // 배열의 모든 토큰을 정수로 변환하여 합산합니다.
    int sum() {
        int total = 0; // 합계값 초기화
        for (String token : tokens) {
            // 각 토큰이 null이거나 비어있으면 예외를 발생시켜 잘못된 입력임을 알립니다.
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            // 정상 토큰이라면 정수로 변환하여 total에 누적합산합니다.
            total += parsePositiveInt(token);
        }
        // 모든 토큰 합산 결과 반환
        return total;
    }

    // 개별 문자열 토큰을 양의 정수로 변환합니다.
    private static int parsePositiveInt(String token) {
        String normalized = token.trim(); // 앞뒤 공백 제거
        // 공백만 있는 토큰이면 예외 처리
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        try {
            int value = Integer.parseInt(normalized); // 문자열을 정수로 변환
            if (value < 0) { // 음수이면 예외 처리
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            return value; // 정상값 반환
        } catch (NumberFormatException e) {
            // 숫자 형식이 아닌 경우(예: 'abc', '2.5' 등) 예외 처리
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
    }
}
