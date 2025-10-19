package calculator;

import java.util.Arrays;
import java.util.List;

class Parser {
    private static final String DEFAULT_REGEX = "[,:]";

    List<String> parseDefault(String input) {
        // 후미 구분자 케이스도 감지할 수 있도록 빈 토큰 보존(-1)
        return Arrays.asList(input.split(DEFAULT_REGEX, -1));
    }
}