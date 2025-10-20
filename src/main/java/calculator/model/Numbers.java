package calculator.model;

import java.util.List;

public class Numbers {

    private final List<Integer> values;

    public Numbers(List<Integer> values) {
        this.values = List.copyOf(values);
    }

    public static Numbers from(List<String> splitValue) {
        try {
            return new Numbers(splitValue.stream().map(Integer::parseInt).toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력가능합니다");
        }
    }

    public Integer getSum() {
        return values.stream().reduce(0, Integer::sum);
    }
}
