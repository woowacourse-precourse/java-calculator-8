package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringParser {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    private final String text;

    public StringParser(String text) {
        this.text = text;
    }

    public Numbers parse() {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (matcher.find()) {
            Delimiter customDelimiter = new Delimiter(matcher.group(1));
            String numbersText = matcher.group(2);
            return toNumbers(split(numbersText, customDelimiter));
        }
        return toNumbers(split(text, Delimiter.DEFAULT_DELIMITER));
    }

    private List<String> split(String targetText, Delimiter delimiter) {
        if (targetText == null || targetText.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(targetText.split(delimiter.getRegex()));
    }

    private Numbers toNumbers(List<String> stringNumbers) {
        List<Integer> parsedNumbers = stringNumbers.stream()
            .map(this::parsePositiveInt)
            .collect(Collectors.toList());
        return new Numbers(parsedNumbers);
    }

    private int parsePositiveInt(String s) {
        try {
            int number = Integer.parseInt(s.trim());
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자 형식입니다: " + s);
        }
    }
}