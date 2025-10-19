package calculator;

import calculator.domain.PositiveNumber;
import calculator.parser.DelimiterParser;
import calculator.parser.StringSplitter;

import java.util.Arrays;
import java.util.Set;

public class Calculator {

    public static int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        // 구분자 추출
        Set<String> delimiters = DelimiterParser.extractDelimiters(input);

        // 구분자 선언부 제거
        String content = DelimiterParser.removeDelimiterSection(input);

        // 문자열 분리
        String[] tokens = StringSplitter.split(content, delimiters);

        // 각 토큰을 PositiveNumber로 검증 후 합산
        return Arrays.stream(tokens)
                .mapToInt(token -> new PositiveNumber(token).getValue())
                .sum();
    }
}
