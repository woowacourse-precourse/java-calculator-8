package calculator;

import calculator.strategy.CustomDelimiterStrategy;
import calculator.strategy.DefaultDelimiterStrategy;
import calculator.strategy.DelimiterStrategy;
import java.util.Arrays;
import java.util.List;

/**
 * 입력값을 파싱하는 클래스
 */
public class InputParser {
    private static final String DELIMITER_PREFIX = "//";

    public List<Integer> parseInput(String input) {

        if (input == null || input.isEmpty()) {
            return List.of(0);
        }

        // 구분자 처리 전략 선택
        DelimiterStrategy strategy = selectStrategy(input);

        return convertToInteger(strategy.split(input));
    }

    private DelimiterStrategy selectStrategy(String input) {
        if(input.startsWith(DELIMITER_PREFIX)){
            return new CustomDelimiterStrategy();
        }
        return new DefaultDelimiterStrategy();
    }

    private List<Integer> convertToInteger(String[] numbers) {
        return Arrays.stream(numbers)
                .map(String::trim)
                .map(this::parseAndValidate)
                .toList();
    }

    private Integer parseAndValidate(String numString) {
        try {
            int number = Integer.parseInt(numString);
            if(number < 0){
                throw new IllegalArgumentException("음수 입력 불가");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값 포함");
        }
    }

}
