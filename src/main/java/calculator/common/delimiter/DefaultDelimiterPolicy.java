package calculator.common.delimiter;

import java.util.regex.Pattern;

import static calculator.common.constant.DelimiterConstant.DEFAULT_DELIMITERS;

public final class DefaultDelimiterPolicy implements DelimiterPolicy {

    public static final DefaultDelimiterPolicy INSTANCE = new DefaultDelimiterPolicy();
    private static final Pattern DEFAULT = Pattern.compile(DEFAULT_DELIMITERS);

    private DefaultDelimiterPolicy() {}

    @Override
    public String[] split(String numbers) {
        return DEFAULT.split(numbers, -1);
    }
}
