package calculator;

import calculator.strategy.CustomDelimiterStrategy;
import calculator.strategy.DefaultDelimiterStrategy;
import calculator.strategy.DelimiterStrategy;
import java.util.List;

/**
 * 입력값을 파싱하는 클래스
 */
public class InputParser {
    private static final String DELIMITER_PREFIX = "//";
    private static final String DELIMITER_SUFFIX = "\n";

    public List<Integer> parseInput(String input) {

        if (input == null || input.isEmpty()) {
            return List.of(0);
        }

        DelimiterStrategy strategy = selectStrategy(input);

        return null;
    }

    private DelimiterStrategy selectStrategy(String input) {
        if(input.startsWith(DELIMITER_PREFIX)){
            String delimiter = input.substring(DELIMITER_PREFIX.length(), input.indexOf(DELIMITER_SUFFIX));
            return new CustomDelimiterStrategy(delimiter);
        }
        return new DefaultDelimiterStrategy();
    }


}
