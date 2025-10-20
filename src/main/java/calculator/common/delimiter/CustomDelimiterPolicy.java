package calculator.common.delimiter;

import java.util.regex.Pattern;

public final class CustomDelimiterPolicy implements DelimiterPolicy {

    private final Pattern pattern;

    public CustomDelimiterPolicy(String delimiter) {
        this.pattern = Pattern.compile(Pattern.quote(delimiter));
    }

    @Override
    public String[] split(String numbers) {
        return pattern.split(numbers, -1);
    }
}
