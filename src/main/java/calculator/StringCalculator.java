package calculator;

import java.util.regex.Pattern;

/**
 * 문자열 덧셈 계산기. - 쉼표(,) 또는 콜론(:)으로 구분된 숫자를 더한다. - 커스텀 구분자: "//{구분자}\n{숫자들}" 형식
 * - 잘못된 입력은 IllegalArgumentException을 던진다.
 */

public class StringCalculator {

    /**
     * 문자열을 파싱해 숫자의 합을 반환한다.
     *
     * @param input 사용자가 입력한 문자열
     * @return 숫자의 총합
     * @throws IllegalArgumentException 잘못된 입력일 경우
     */

    public int add(String input) { // 문자열을 받아 숫자들의 합을 계산하는 진입 메서드
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String trimmed = input.trim(); // 앞뒤 공백 제거

        // 콘솔에서 "\n"로 입력되는 경우를 실제 문자로 변환
        trimmed = trimmed.replace("\\n", "\n");

        String delimiterPattern = "[,:]"; // 기본 구분자 정규식: 쉼표 또는 콜론
        if (trimmed.startsWith("//")) { // 커스텀 구분자 형식이면(//로 시작)
            int newlineIndex = trimmed.indexOf('\n');
            validateCustom(newlineIndex); // 검증(//x\n 형태인지 확인)

            String customDelimiter = trimmed.substring(2, newlineIndex);
            if (customDelimiter.length() != 1) { // 한 글자 구분자만 허용(요구사항)
                throw new IllegalArgumentException("구분자는 한 글자여야 합니다.");
            }
            delimiterPattern = // 최종 구분자 패턴
                    Pattern.quote(customDelimiter) + "|[,:]";
            trimmed = trimmed.substring(newlineIndex + 1);
        }

        String[] tokens = trimmed.split(delimiterPattern, -1);
        return sumTokens(tokens); // 분리된 토큰 합산

    }

    // 커스텀 구분자 포맷 검증
    private void validateCustom(int newlineIndex) {
        if (newlineIndex <= 2) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
        }
    }

    // 토큰 배열의 합을 계산
    private int sumTokens(String[] tokens) {
        return 1;
    }

    // 문자열이 양의 정수인지 검증 후 반환
    private int positiveInteger(String token) {
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다: " + token);
            }
        }

        int number = Integer.parseInt(token);
        if (number <= 0) {
            throw new IllegalArgumentException("0 또는 음수는 입력할 수 없습니다: " + token);
        }
        return number;
    }
}
