package calculator.domain;

import java.util.List;

public class Numbers {

    private final List<Integer> value;

    public Numbers(List<Integer> value) {
        this.value = value;
    }

    public Integer getSumOfNumbers() {
        Integer result = 0;
        for (Integer number : value) {
            result += number;
        }
        return result;
    }
}
