package calculator.divider;

import calculator.domain.Delimiters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    public static List<Integer> separateByParsers(Delimiters delimiters, String origin) {
        String parsingTarget = divideIfCustomParserExist(delimiters, origin);
        List<Integer> result = new ArrayList<>();
        String separator = delimiters.buildSeparator();
        List<String> resultAfterSeparate = Arrays.stream(parsingTarget.split(separator)).toList();
        for (String eachResult : resultAfterSeparate) {
            result.add(extractNumber(eachResult));
        }
        return result;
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
