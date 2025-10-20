package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 문자열을 받아 덧셈 연산을 수행하는 유틸리티 클래스.
 */
public class StringAddCalculator {

    private static final String DEFAULT_DELIMITERS = ",|:";

    /**
     * 입력 문자열을 계산하여 합계를 반환한다.
     *
     * @param input 사용자 입력 문자열
     * @return 모든 숫자의 합
     * @throws IllegalArgumentException 잘못된 포맷 혹은 음수 입력 시
     */
    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = split(input);
        return sum(numbers);
    }

    /**
     * 입력 문자열을 구분자를 기준으로 분리한다.
     * 기본 구분자는 쉼표(,)와 콜론(:)이다.
     * "//[구분자]\n" 형식이 있으면 커스텀 구분자를 사용한다.
     */
    private static String[] split(String input) {
        // 테스트 환경(run 메서드로 전달된 문자열)은 \\n으로 들어옴
        // 실제 사용자 입력(Console.readLine())은 \n으로 들어옴
        String normalized = input.replace("\\n", "\n");

        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(normalized);
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String target = matcher.group(2);
            return target.split(Pattern.quote(customDelimiter));
        }
        return normalized.split(",|:");
    }




    /**
     * 분리된 숫자 문자열을 정수로 변환하여 합산한다.
     *
     * @throws IllegalArgumentException 음수 또는 비숫자 입력 시
     */
    private static int sum(String[] numbers) {
        int total = 0;
        for (String value : numbers) {
            int number = toPositiveInt(value);
            total += number;
        }
        return total;
    }

    /**
     * 문자열을 양의 정수로 변환한다.
     */
    private static int toPositiveInt(String value) {
        try {
            int number = Integer.parseInt(value);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자로 변환할 수 없습니다: " + value);
        }
    }
}
