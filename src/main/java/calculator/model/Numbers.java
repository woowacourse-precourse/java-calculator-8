package calculator.model;

import static calculator.exception.ErrorMessages.OUT_OF_INTEGER_RANGE;
import static calculator.exception.ErrorMessages.POSITIVE_NUMBER_ONLY;

import java.util.List;

/**
 * 사용자 입력으로부터 추출된 유효한 양수 모음 클래스로, 1. 유효성 검증 2. 합산 기능 문자열 계산기에서 추출된 숫자들을 안전하게 다루기 위한 도메인 객체로 활용된다.
 */
public class Numbers {
    private final List<Integer> values;

    public Numbers(List<Integer> values) {
        validate(values);
        this.values = values;
    }

    private void validate(List<Integer> values) {
        if (values == null || values.isEmpty()) {
            return; // null은 sum()에서 0으로 처리
        }

        for (int value : values) {
            if (value <= 0) {
                throw new IllegalArgumentException(POSITIVE_NUMBER_ONLY);
            }
        }
    }

    public List<Integer> getValues() {
        return values;
    }

    public int sum() {
        if (values == null || values.isEmpty()) {
            return 0;
        }

        int result = 0;
        for (int number : values) {
            try {
                result = Math.addExact(result, number);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException(OUT_OF_INTEGER_RANGE);
            }
        }
        return result;
    }
}
