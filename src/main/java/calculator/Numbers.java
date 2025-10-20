package calculator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Numbers {
    private final List<PositiveNumber> values;

    private Numbers(List<PositiveNumber> values) {
        this.values = values;
    }

    public static Numbers from(String text, Delimiter delimiter) {
        if (text.isEmpty()) {
            return Numbers.empty();
        }

        List<PositiveNumber> numbers = new ArrayList<>();
        String[] tokens = text.split(delimiter.pattern());
        for (String token : tokens) {
            numbers.add(PositiveNumber.from(token));
        }
        return new Numbers(Collections.unmodifiableList(numbers));
    }

    public static Numbers empty() {
        return new Numbers(Collections.emptyList());
    }

    public int sum() {
        int total = 0;
        for (PositiveNumber number : values) {
            total += number.toInt();
        }
        return total;
    }
}
