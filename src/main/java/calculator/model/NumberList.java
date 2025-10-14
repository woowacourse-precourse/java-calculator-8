package calculator.model;

import java.util.List;
import java.util.stream.Stream;

public class NumberList {

    private final List<Integer> numberList;

    public NumberList(List<Integer> numberList) {
        this.numberList = numberList;
    }

    public Stream<Integer> stream() {
        return numberList.stream();
    }
}
