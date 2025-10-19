package calculator.domain;

import java.util.List;

/**
 * 합계를 계산 후, 반환해주는 클래스입니다.
 */
public class Numbers {
    private final List<Double> numbers;

    /**
     * 입력 받은 숫자들을 멤버 변수로 초기화합니다.
     * 유효성 검사를 거친 후, 통과한 숫자들만이 멤버 변수의 자격을 얻습니다.
     *
     * @param numbers Parsing클래스에서 파싱 후, 보내온 숫자들
     * @throws IllegalArgumentException 유효성 검사에서, 음수로 판단되면 발생합니다.
     */
    public Numbers(List<Double> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Double> numbers) {
        if (numbers.stream().anyMatch(number -> number < 0.0)) {
            throw new IllegalArgumentException("음수 금지");
        }
    }

    /**
     * 숫자들의 합을 계산하여 반환합니다.
     *
     * @return OutputView 클래스에서 최종 포맷팅할 합을 반환합니다.
     */
    public double sum() {
        return numbers.stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }
}