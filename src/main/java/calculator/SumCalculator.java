package calculator;

/**
 * 숫자 배열의 합계를 계산하는 클래스.
 */
public class SumCalculator {
    /**
     * 숫자 문자열 배열을 더한 결과를 반환한다.
     * 빈 문자열은 0으로 처리한다.
     *
     * @param numbers 더할 숫자 문자열 배열
     * @return 모든 숫자의 합
     */
    public static int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                result += Integer.parseInt(number);
            }
        }
        return result;
    }
}