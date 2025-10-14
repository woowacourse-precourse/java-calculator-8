package calculator.divider;

import calculator.domain.Parser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputDivider {

    private final Parser parser;

    public InputDivider(Parser parser) {
        this.parser = parser;
    }

    private String divideIfCustomParserExist(String origin) {
        if (parser.isHaveCustomerParser()) {
            return origin.substring(5);
        }
        return origin;
    }

    public List<Integer> separateByParsers(String origin) {
        String parsingTarget = divideIfCustomParserExist(origin);
        List<Integer> result = new ArrayList<>();
        String separator = parser.buildSeparator();
        List<String> resultAfterSeparate = Arrays.stream(parsingTarget.split(separator)).toList();
        for (String eachResult : resultAfterSeparate) {
            result.add(getNumber(eachResult));
        }
        return result;
    }

    private Integer getNumber(String numberToSwitch) {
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
