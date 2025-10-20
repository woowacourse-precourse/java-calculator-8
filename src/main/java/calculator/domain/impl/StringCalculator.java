package calculator.domain.impl;

import calculator.domain.Calculator;
import java.util.Arrays;

/**
 * {@link Calculator} 인터페이스의 표준 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.20
 */
public class StringCalculator implements Calculator {
    private static final String DEFAULT_DELIMITERS = ",|:";

    /**
     * {@inheritDoc}
     * <p>
     * 쉼표(,) 또는 콜론(:)을 구분자로 사용하여 분리한 숫자들의 합을 계산합니다.
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return sum(text.split(DEFAULT_DELIMITERS));
    }

    /**
     * 문자열 배열을 정수 배열로 변환하여 총합을 구한다.
     *
     * @param numbers 합산할 숫자 문자열 배열
     * @return 숫자들의 총합
     */
    private int sum(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
