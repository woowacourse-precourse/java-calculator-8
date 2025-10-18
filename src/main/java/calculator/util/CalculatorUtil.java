package calculator.util;

import java.math.BigDecimal;

public class CalculatorUtil {
    public static String[] splitStringNum(String input, String separator) {
        return input.split("[" + separator + "]");
    }

    public static BigDecimal toBigDecimal(String num) {
        return new BigDecimal(num.trim());
    }
}
