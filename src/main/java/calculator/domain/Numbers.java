package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Numbers {

    private List<Integer> value;

    public Numbers() {
        this.value = new ArrayList<>();
    }

    public void addAll(List<Integer> numbers) {
        value.addAll(numbers);
    }

    public Integer getSumOfNumbers() {
        Integer result = 0;
        for (Integer number : value) {
            result += number;
        }
        return result;
    }
}
