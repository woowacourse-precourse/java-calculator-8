package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<Integer> values;

    public Numbers(String[] stringNumbers) {
        this.values = new ArrayList<>();
        for (String s : stringNumbers) {
            values.add(Integer.parseInt(s));
        }
    }

    public int sum() {
        int total = 0;
        for (int i : values) {
            total += i;
        }
        return total;
    }
}
