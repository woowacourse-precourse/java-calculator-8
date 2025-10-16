package calculator.divider;

import calculator.domain.Delimiters;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    public static List<BigDecimal> separateByParsers(Delimiters delimiters, String origin) {
        String parsingTarget = divideIfCustomParserExist(delimiters, origin);
        String separator = delimiters.buildSeparator();
        return Arrays.stream(parsingTarget.split(separator))
                .map(InputDivider::extractNumber)
                .toList();
    }

    private static String divideIfCustomParserExist(Delimiters delimiters, String origin) {
        if (delimiters.isHaveCustomerDelimiter()) {
            return origin.substring(5);
        }
        return origin;
    }

    private static BigDecimal extractNumber(String numberToSwitch) {
        BigDecimal number;
        try {
            number = new BigDecimal(numberToSwitch);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력값 입니다.");
        }
        if (number.compareTo(new BigDecimal(0)) < 0) {
            throw new IllegalArgumentException("음수가 입력될 수 없습니다.");
        }
        return number;
    }
}
