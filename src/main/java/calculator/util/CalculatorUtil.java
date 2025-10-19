package calculator.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CalculatorUtil {
    public static String[] splitStringNum(String input, String separator) {
        return input.split("[" + separator + "]");
    }

    public static List<BigDecimal> toBigDecimal(String[] numbers) {
        List<BigDecimal> result = new ArrayList<>(numbers.length);
        for (String number : numbers) {
            result.add(new BigDecimal(number));
        }
        return result;
    }
}
