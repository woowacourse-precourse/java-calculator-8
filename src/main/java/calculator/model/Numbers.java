package calculator.model;

import java.util.List;

public class Numbers {

    private final List<Integer> values;

    public Numbers(List<Integer> values) {
        this.values = List.copyOf(values);
    }

    public static Numbers from(List<String> splitValues) {
        try {
            return new Numbers(splitValues.stream()
                    .peek(Numbers::validatePositiveNumber)
                    .map(Integer::parseInt)
                    .toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력가능합니다");
        }
    }

    private static void validatePositiveNumber(String splitValue) {
        if (splitValue.startsWith("-")) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }

    public Integer getSum() {
        return values.stream().reduce(0, Integer::sum);
    }
}
