package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 문자열 덧셈 계산 로직을 담당하는 클래스이다.
 * <p>
 * - 쉼표(,) 또는 콜론(:)을 구분자로 숫자를 더한다. <br>
 * - 커스텀 구분자("//{구분자}\\n{숫자}") 형식을 지원한다. <br>
 * - 음수가 포함될 경우 예외를 발생시킨다.
 */
public class StringCalculator {

    /**
     * 입력된 문자열을 해석하여 총합을 계산한다.
     *
     * @param input 사용자로부터 입력받은 문자열
     * @return 문자열 안의 모든 숫자의 합
     * @throws IllegalArgumentException 잘못된 형식의 입력 또는 음수가 포함된 경우 발생
     */
    public static int calculate(String input) {
        // 입력이 비어 있거나 null인 경우 합은 0으로 처리
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자: 쉼표(,) 또는 콜론(:)
        String delimiter = ",|:";

        // 커스텀 구분자 패턴 추출 정규식: //"구분자"\n"숫자들"
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);

        // 커스텀 구분자 형식이 올바른 경우
        if (matcher.matches()) {
            delimiter = matcher.group(1); // 그룹 1: 구분자 문자
            input = matcher.group(2);     // 그룹 2: 실제 숫자 문자열
        }
        // "//"로 시작했지만 형식이 잘못된 경우
        else if (input.startsWith("//")) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
        }

        // 구분자를 기준으로 숫자 분리
        String[] numbers = input.split(delimiter);
        int sum = 0;

        // 각 숫자를 양수로 변환 후 합산
        for (String number : numbers) {
            int parsedNumber = toPositiveNumber(number);
            sum += parsedNumber;
        }

        return sum;
    }

    /**
     * 문자열을 정수로 변환하고 음수 여부를 검사한다.
     *
     * @param number 변환할 숫자 문자열
     * @return 양수 정수 값
     * @throws IllegalArgumentException 음수가 포함된 경우 발생
     */
    private static int toPositiveNumber(String number) {
        int parsedNumber = Integer.parseInt(number.trim());

        // 음수 입력 시 예외 발생
        if (parsedNumber < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다. : " + number);
        }

        return parsedNumber;
    }
}