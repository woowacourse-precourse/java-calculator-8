package calculator.domain.parser;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Numbers {
    private final List<Integer> values;

    public Numbers(String[] strNums) {
        this.values = Arrays.stream(strNums)
            .map(s -> {
                try {
                    return Integer.parseInt(s);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("유효하지 않은 숫자 혀 ㅇ식입니다: " + s, e);
                }
            })
            .collect(Collectors.toList());
    }

    public int sum() {
        return values.stream()
            .mapToInt(Integer::intValue)
            .sum();
    }

}
