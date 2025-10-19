package calculator.calculate;

import java.util.List;

public class Calculate {

    public static int sum(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(n -> n)
                .sum();
    }
}
