package calculator.util;

import java.util.regex.Pattern;

public class DelimiterRegexConstant {

    public static final String DEFAULT_DELIMITERS = "[,:]";

    public static final Pattern CUSTOM_INPUT_PATTERN = Pattern.compile("//(.*)\\\\n(.*)");

    public static final String NUMBER_REGEX = "[0-9]+";

}
