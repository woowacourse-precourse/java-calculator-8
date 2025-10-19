package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Extractor {

    private final Pattern delimiterPattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n).*");

    public Delimiter extractDelimiter(String input) {
        if (input.startsWith("//")) {
            return findCustomDelimiter(input);
        }
        return new Delimiter();
    }

    public List<Integer> extractNumbers(String input, Delimiter delimiter) {
        String delimiterRegex = delimiter.getDelimiterRegex();
        validateInputPattern(input, delimiterRegex);

        String numbers = extractPartOfNumbers(input);
        String[] splitNumbers = numbers.split(delimiterRegex);

        return Arrays.stream(splitNumbers)
                .map(Integer::valueOf)
                .toList();
    }

    // 커스텀 구분자: 0..1
    // 기본 숫자   : 1..n
    // 구분자와 숫자: 0..n
    // TODO: 공백 입력 가능하지 확인하기 (^, $)
    private String extractPartOfNumbers(String input) {
        if (input.startsWith("//")) {
            return input.substring(5);
        }
        return input;
    }

    private Delimiter findCustomDelimiter(String input) {
        validateCustomDelimiter(input);
        char delimiter = input.charAt(2);
        return new Delimiter(String.valueOf(delimiter));
    }

    private void validateInputPattern(String input, String delimiterRegex) {
        Pattern inputPattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n)?[0-9]+(" + delimiterRegex + "[0-9]+)*");
        if (inputPattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }

    private void validateCustomDelimiter(String input) {
        if (delimiterPattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }
}
