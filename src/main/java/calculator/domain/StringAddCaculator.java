package calculator.domain;

import java.util.Arrays;

/**
 * 핵심 비즈니스 로직만 구성 
 * 입력은 Application에서 관리
 */
public class StringAddCaculator {

    public int addString(String input) {
        if (input != null) {
            String trimmed = input.trim();
            // "\"\""로 입력되는 경우 ""로 대체
            if (trimmed.equals("\"\"")) {
                input = "";
            // //;\\n1로 입력되는 경우 \n로 대체
            } else if (input.contains("\\n")) { 
                input = input.replace("\\n", "\n");
            }
        }

        String[] tokens = DelimiterParser.split(input);
        int[] numbers = Validator.parseAndValidate(tokens);
        return Arrays.stream(numbers).sum();
    }


    
}
