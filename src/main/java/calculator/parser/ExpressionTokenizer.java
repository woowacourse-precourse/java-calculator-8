package calculator.parser;

import java.lang.reflect.Array;
import java.util.*;
import java.util.regex.Pattern;


public class ExpressionTokenizer {

    public List<String> tokenize(String expression, List<String> delimiters) {
        if (expression==null || expression.isEmpty()) {
            return Collections.emptyList();
        }

        if (delimiters==null || delimiters.isEmpty()) {
            throw new IllegalArgumentException("구분자 목록이 비어있습니다. 숫자를 추출할 수 없습니다.");
        }

        // 구분자 목록을 가지고 정규식 생성 -> 이를 통해 토크나이징
        String delimiterRegex = buildDelimiterRegex(delimiters);
        String[] tokens = expression.split(delimiterRegex, -1);
        return Collections.unmodifiableList(Arrays.asList(tokens));
    }

    private String buildDelimiterRegex(List<String> delimiters) {
        return delimiters.stream()
                .map(Pattern::quote)
                .reduce((first, second) -> first + "|" + second)
                .orElseThrow(() -> new IllegalArgumentException("구분자 목록이 비어있습니다."));
    }
}
