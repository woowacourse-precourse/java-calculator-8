package calculator.calculate;

import calculator.input.Numbers;

import java.math.BigDecimal;

/**
 * <h2>계산 클래스</h2>
 * 숫자 배열의 합계를 계산합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
public class CalculateService {

    /**
     * <h3>계산 프로세스</h3>
     * 숫자 배열의 합계를 계산합니다.
     * BigDecimal 포함 여부에 따라 다른 계산 방법을 선택합니다.
     *
     * @param numbers 숫자 배열 객체
     * @return Number 합계 (double 또는 BigDecimal)
     * @author Jaeik
     * @since 2025.10.15
     */
    public Number processCalculate(Numbers numbers) {
        if (numbers.isBigDecimal()) {
            return calculateWithBigDecimal(numbers.numbers());
        }
        return calculateWithDouble(numbers.numbers());
    }

    /**
     * <h3>BigDecimal 계산</h3>
     * 모든 숫자를 BigDecimal로 변환하여 합산합니다.
     *
     * @param parsedNumbers 숫자 배열
     * @return BigDecimal 합계
     * @author Jaeik
     * @since 2025.10.15
     */
    private BigDecimal calculateWithBigDecimal(Number[] parsedNumbers) {
        BigDecimal sum = BigDecimal.ZERO;

        for (Number number : parsedNumbers) {
            BigDecimal value = (number instanceof BigDecimal)
                    ? (BigDecimal) number
                    : BigDecimal.valueOf(number.doubleValue());
            sum = sum.add(value);
        }
        return sum;
    }

    /**
     * <h3>double 계산</h3>
     * 결과가 15자리 이상이면 BigDecimal로 전환하여 재계산합니다.
     *
     * @param parsedNumbers 숫자 배열
     * @return Number 합계 (double 또는 BigDecimal)
     * @author Jaeik
     * @since 2025.10.15
     */
    private Number calculateWithDouble(Number[] parsedNumbers) {
        double sum = 0.0;

        for (Number number : parsedNumbers) {
            sum += number.doubleValue();

            if (String.valueOf(sum).length() >= 15) {
                return calculateWithBigDecimal(parsedNumbers);
            }
        }
        return sum;
    }
}
