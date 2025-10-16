package calculator.domain;

import java.util.Arrays;

/**
 * 핵심 비즈니스 로직만 구성 
 * 입력은 Application에서 관리
 */
public class StringAddCaculator {

    public int addString(String input) {
        String[] tokens = DelimiterParser.split(input);
        int[] numbers = Validator.parseAndValidate(tokens);
        return Arrays.stream(numbers).sum();
    }


    
}
