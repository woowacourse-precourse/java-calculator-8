package calculator.util;

import java.util.regex.Pattern;

public class NumberUtils {

    private static final Pattern NUMBER_PATTERN = Pattern.compile("^-?\\d+(\\.\\d+)?$");

    private NumberUtils() {}

    public static boolean isNumber(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }
        return NUMBER_PATTERN.matcher(str).matches();
    }

    public static boolean isPositive(String str) {
        if (!isNumber(str)){
            return false;
        }

        return Double.parseDouble(str) > 0;
    }
}
