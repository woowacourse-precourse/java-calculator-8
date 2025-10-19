package calculator.extractor;

import static calculator.parser.NumberFormatParser.getNumberFormat;

import calculator.domain.Delimiter;

import java.util.Arrays;
import java.util.List;

public class NumberExtractor {

    private final DelimiterPatternBuilder builder;

    public NumberExtractor() {
        this.builder = new DelimiterPatternBuilder();
    }

    public List<Long> parseNumber(List<Delimiter> delimiters, String data) {
        String splitData = getNumberFormat(data);
        String[] numbers = splitNumber(delimiters, splitData);
        return convertToNumbers(numbers);
    }

    private String[] splitNumber(List<Delimiter> delimiters, String splitData) {
        String pattern = builder.buildRegexPattern(delimiters);
        return splitData.split(pattern);
    }

    private List<Long> convertToNumbers(String[] numbers) {
        return Arrays.stream(numbers)
                .filter((s) -> !s.isEmpty())
                .map((numStr) -> {
                    try {
                        return Long.valueOf(numStr);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("입력한 숫자의 범위가 너무 큽니다.");
                    }
                })
                .toList();
    }
}
