package calculator;

import java.util.List;

// 계산 기능 구현
public class StringCalculator {
    private final InputParser parser;

    public StringCalculator(InputParser parser) {
        this.parser = parser;
    }

    // 입력 문자열을 계산하여 결과를 반환
    public int calculate(String input) {
        // 입력 문자열을 파싱하여 숫자 리스트로 변환
        List<Integer> numbers = parser.parse(input);

        // 숫자 리스트의 합을 계산
        return sum(numbers);
    }

    // 숫자 리스트의 합을 계산
    private int sum(List<Integer> numbers) {
        int result = 0;
        for (Integer number : numbers) {
            result += number;
        }
        return result;
    }
}
