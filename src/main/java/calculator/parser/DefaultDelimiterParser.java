package calculator.parser;

import calculator.validator.DelimiterValidator;
import java.util.Arrays;

/**
 *  ;나: 구분자를 기준으로 정수 배열 변환
 */
public class DefaultDelimiterParser implements Parser {

    private final DelimiterValidator validator = new DelimiterValidator();

    @Override
    public int[] parse(String input) {
        validator.validateDefaultDelimiterFormat(input);

        return Arrays.stream(input.split("[,:]"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}

