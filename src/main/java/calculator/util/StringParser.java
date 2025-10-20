package calculator.util;

import calculator.domain.Numbers;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {
    private static final String CUSTOM_DELIMITER_PATTERN = "//(.)\\\\n(.*)";
    private static final String DEFAULT_DELIMITER = "[,:]";
    public Numbers parse(String input) {
        if (input == null || input.isEmpty()) {
            return new Numbers(List.of(0));
        }
        String delimiter = DEFAULT_DELIMITER;
        String numbersPart = input;
        Matcher matcher = Pattern.compile(CUSTOM_DELIMITER_PATTERN).matcher(input);
        if (matcher.matches()) {
            delimiter = Pattern.quote(matcher.group(1));
            numbersPart = matcher.group(2);
        }
        try {
            List<Integer> values = Arrays.stream(numbersPart.split(delimiter))
                    .map(String::trim)
                    .map(s -> s.isEmpty() ? 0 : Integer.parseInt(s))
                    .toList();
            return new Numbers(values); // 음수 검증은 Numbers에서 처리
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력 형식입니다.");
        }
    }

}
