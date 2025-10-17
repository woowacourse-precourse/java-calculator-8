package calculator.global.util;

import java.util.regex.Pattern;

public class RegexUtil {
    private RegexUtil() {}

    public static String quote(String s) { return s == null ? "" : Pattern.quote(s); }
}

