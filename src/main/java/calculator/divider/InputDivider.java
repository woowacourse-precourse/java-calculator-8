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
        if (parser.getParsers().size() >= 3) {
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
            result.add(Integer.parseInt(eachResult));
        }
        return result;
    }
}
