package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {

    private final List<Number> numbers;

    public Numbers(String[] stringNumbers) {
        this.numbers = new ArrayList<>();
        for (String s : stringNumbers) {
            this.numbers.add(new Number(s));
        }
    }

    public Number sum() {
        Number total = Number.ZERO;
        for (Number number : numbers) {
            total = total.add(number);
        }
        return total;
    }
}
