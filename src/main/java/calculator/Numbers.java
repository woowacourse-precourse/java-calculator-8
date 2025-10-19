package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<Integer> values;

    public Numbers(String[] stringNumbers) {
        this.values = new ArrayList<>();
        for (String s : stringNumbers) {
            int number = Integer.parseInt(s);

            if (number < 0) {
                throw new IllegalArgumentException("양수만 입력해야 합니다.");
            }
            values.add(number);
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
