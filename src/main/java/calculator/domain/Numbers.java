package calculator.domain;

import java.util.List;

public class Numbers {
    //입력값 유효성 검사 및 숫자 리스트 관리
    private final List<Integer> values;
    public Numbers(List<Integer> values) {
        validateNumbers(values);
        this.values = List.copyOf(values);
    }
    public List<Integer> getValues() {
        return values;
    }
    private void validateNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("숫자가 입력되지 않았습니다.");
        }
        if (numbers.stream().anyMatch(v -> v < 0)) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }
    }
}
