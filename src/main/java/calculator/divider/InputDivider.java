package calculator.divider;

import calculator.domain.Delimiters;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    public static List<Integer> separateByParsers(Delimiters delimiters, String origin) {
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

    private static Integer extractNumber(String numberToSwitch) {
        int number;
        try {
            number = Integer.parseInt(numberToSwitch);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력값 입니다.");
        }
        if (number < 0) {
            throw new IllegalArgumentException("음수가 입력될 수 없습니다.");
        }
        return number;
    }
}
