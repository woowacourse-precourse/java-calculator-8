package calculator;

import java.util.List;

public class Calculator {
    public int total(List<Integer> numbers) {
        int result = 0;
        for (int n : numbers) {
            result += n;
        }
        return result;
    }
}
