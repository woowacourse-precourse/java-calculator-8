package calculator;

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

        String[] tokens = input.split("[,:]"); // 기본 구분자 정규식: 쉼표 또는 콜론
        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token); // 정수 변환 및 합산
        }

        return sum;

    }

}
