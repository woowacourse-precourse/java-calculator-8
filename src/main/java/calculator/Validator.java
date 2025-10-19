package calculator;

/**
 * 입력값 검증 기능을 제공하는 클래스.
 */
public class Validator {
    /**
     * 숫자 문자열 배열을 검증한다.
     * 음수 또는 잘못된 입력이 있으면 예외를 발생시킨다.
     *
     * @param numbers 검증할 숫자 문자열 배열
     * @throws IllegalArgumentException 음수 또는 잘못된 입력이 있을 경우
     */
    public static void validateNumbers(String[] numbers) {
        for (String number : numbers) {
            validateSingleNumber(number);
        }
    }

    /**
     * 각각의 숫자 문자열을 검증한다.
     *
     * @param number 검증할 숫자 문자열
     * @throws IllegalArgumentException 음수 또는 잘못된 입력일 경우
     */
    private static void validateSingleNumber(String number) {
        if (number.isEmpty()) {
            return;
        }

        try {
            int value = Integer.parseInt(number);
            if (value < 0) {
                throw new IllegalArgumentException();
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}