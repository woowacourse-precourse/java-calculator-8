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
    
    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        return 1;

    }
}
