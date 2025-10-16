package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//문자열 숫자들의 처리를 책임질 클래스
public class Numbers {
    private final List<Long> numbers;

    public Numbers(String[] numberStrings) {
        this.numbers = Arrays.stream(numberStrings)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Utils::convertToLong)         // Long으로 변환
                .collect(Collectors.toList());
    }

    public Sum plus() {
        Long sum = numbers.stream()
                .mapToLong(Long::longValue)
                .sum();
        return new Sum(sum);
    }
}
