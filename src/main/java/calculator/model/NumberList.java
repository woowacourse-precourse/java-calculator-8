package calculator.model;

import java.util.List;
import java.util.stream.Stream;

public class NumberList {

    private final List<Integer> numbers;

    public NumberList(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public Stream<Integer> stream() {
        return numbers.stream();
    }
}
