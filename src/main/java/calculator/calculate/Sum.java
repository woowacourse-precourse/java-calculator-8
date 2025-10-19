package calculator.calculate;

import java.util.List;

public class Sum {

    public int sum(List<Integer> numbers) {
        // todo: 여기서 이제 Int를 벗어나는 범위가 된다면 어떻게 처리할 것인가?
        return numbers.stream().mapToInt(n -> n).sum();
    }
}
