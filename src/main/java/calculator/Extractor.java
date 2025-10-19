package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Extractor {

    private final Pattern delimiterPattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n).*");

    public Delimiter extractDelimiter(String input) {
        validate(input);
        char delimiter = input.charAt(2);
        return new Delimiter(String.valueOf(delimiter));
    }

    // TODO: 숫자 패턴 확인
    public List<Integer> extractNumbers(String numbers, Delimiter delimiter) {
        String delimiterRegex = delimiter.getDelimiterRegex();
        String[] splitNumbers = numbers.split(delimiterRegex);

        return Arrays.stream(splitNumbers)
                .map(Integer::valueOf)
                .toList();
    }

    private void validate(String input) {
        if (delimiterPattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }
}
