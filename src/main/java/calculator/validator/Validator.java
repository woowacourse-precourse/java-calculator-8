package calculator.validator;

import java.util.List;

/**
 * 검증 메소드
 * 1. 비어있는지 검증
 * 2. 입력값에 허용된 문자 외 다른 문자가 포함되어있는지 검증
 * 3. 숫자가 음수인지 검증
 */
public class Validator {

    // 입력값이 null이거나 빈 문자열일경우 true를 반환
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    // 입력값에 허용된 문자만 존재하는지 검증
    public static void validateCharacter(String input, String separator) {

        // 허용된 문자(숫자, 구분자, 개행, //) 외의 다른 문자가 있는지 체크
        String allowedRegex = "[0-9" + separator.replace("|", "") + "\n/]*";
        if (!input.matches(allowedRegex)) {
            throw new IllegalArgumentException("잘못된 문자가 포함되어 있습니다: " + input);
        }
    }

    // 리스트 내 음수가 포함되어있는지 검증
    public static void validateNegativeNumbers(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("음수인 숫자가 포함되어있습니다.");
            }
        }
    }
}
