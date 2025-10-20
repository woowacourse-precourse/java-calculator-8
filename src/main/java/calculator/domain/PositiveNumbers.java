package calculator.domain;

import java.util.List;
import java.util.Objects;

/**
 * 양의 정수(Positive Integer)들의 불변 집합을 표현하는 값 객체(Value Object)입니다.
 * <p>
 * 이 클래스는 내부 리스트를 방어 복사하여 외부에서 변경할 수 없도록 보장하며, 음수를 포함할 경우 객체 생성 시 예외를 발생시킵니다.
 * </p>
 *
 * <p>예시:</p>
 * <pre>
 * PositiveNumbers numbers = PositiveNumbers.of(List.of(1, 2, 3));
 * long sum = numbers.sum(); // 6
 * </pre>
 *
 * <p>예외 상황:</p>
 * <ul>
 *   <li>null 리스트 입력 시 {@link NullPointerException}</li>
 *   <li>음수가 포함된 리스트 입력 시 {@link IllegalArgumentException}</li>
 * </ul>
 */
public final class PositiveNumbers {

    private final List<Integer> values;

    private PositiveNumbers(List<Integer> values) {
        validate(values);
        this.values = List.copyOf(values); // 방어 복사로 불변 리스트 유지
    }

    /**
     * 주어진 숫자 리스트로 {@code PositiveNumbers} 인스턴스를 생성합니다.
     *
     * @param numbers 양의 정수 리스트
     * @return PositiveNumbers 객체
     * @throws NullPointerException     numbers가 null인 경우
     * @throws IllegalArgumentException 음수가 포함된 경우
     */
    public static PositiveNumbers of(List<Integer> numbers) {
        return new PositiveNumbers(numbers);
    }

    /**
     * 모든 값의 합계를 계산합니다.
     *
     * @return 리스트에 포함된 모든 값의 합
     */
    public long sum() {
        return values.stream()
                .mapToLong(Integer::longValue)
                .sum();
    }

    /**
     * 입력 값 검증: null 또는 음수 포함 여부 확인.
     *
     * @param numbers 검증 대상 리스트
     * @throws NullPointerException     numbers가 null인 경우
     * @throws IllegalArgumentException 음수가 포함된 경우
     */
    private void validate(List<Integer> numbers) {
        Objects.requireNonNull(numbers, "숫자 리스트가 null입니다.");

        boolean hasNegative = numbers.stream().anyMatch(number -> number < 0);
        if (hasNegative) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + numbers);
        }
    }
}