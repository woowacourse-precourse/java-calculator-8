package model.domain;

import java.util.Iterator;
import java.util.List;

public class Numbers implements Iterable<Number> {
    private final List<Number> numbers;

    public Numbers(List<Number> numbers) {
        this.numbers = List.copyOf(numbers);
    }

    @Override
    public Iterator<Number> iterator() {
        return numbers.iterator();
    }

}
