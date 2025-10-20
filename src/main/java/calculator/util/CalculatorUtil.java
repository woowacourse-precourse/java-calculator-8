package calculator.util;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class CalculatorUtil {
    public static String[] splitStringNum(String input, String separator) {
        return input.split("[" + separator + "]");
    }

    public static List<BigDecimal> toBigDecimal(String[] numbers) {
        return Arrays.stream(numbers).map(BigDecimal::new).toList();
    }
}
