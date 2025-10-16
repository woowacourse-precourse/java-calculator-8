package calculator;

import java.util.regex.Pattern;

public class Utils {
    public static boolean isChar(String s) {
        return s.length() == 1;
    }

    public static Long convertToLong(String num) {
        final Pattern NUMERIC_PATTERN = Pattern.compile("-?\\d+");
        if (num == null || !NUMERIC_PATTERN.matcher(num).matches()) {
            throw new IllegalArgumentException("입력값은 숫자여야 합니다: " + num);
        }
        return Long.parseLong(num);
    }

}
