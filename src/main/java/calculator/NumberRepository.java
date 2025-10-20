package calculator;

import java.util.ArrayList;
import java.util.List;

public class NumberRepository {
    List<Integer> numbers;

    NumberRepository() {
        numbers = new ArrayList<>();
    }

    public void setNumbers(int number) {
        this.numbers.add(number);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
