package calculator.model.delimiter;

import java.util.regex.Pattern;

public final class CustomDelimiterPolicy implements DelimiterPolicy {

    private static final int KEEP_EMPTY_TOKENS = -1;
    private final Pattern pattern;

    public CustomDelimiterPolicy(String delimiter) {
        this.pattern = Pattern.compile(Pattern.quote(delimiter));
    }

    @Override
    public String[] split(String numbers) {
        return pattern.split(numbers, KEEP_EMPTY_TOKENS);
    }
}
