package calculator.strategy;

import java.util.regex.Pattern;

public class CustomDelimiterStrategy implements DelimiterStrategy {

    private final String delimiter;

    public CustomDelimiterStrategy(String delimiter) {
        // Pattern.quote() : 특수 문자를 일반 문자로 이스케이프 처리함.
        this.delimiter = Pattern.quote(delimiter);
    }

    @Override
    public String[] split(String input) {
        return input.split(delimiter);
    }


}
