package calculator.domain;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Parsing {
    private final String input;
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\n(.*)");
    private static final Pattern STANDARD_NUMBER_PATTERN = Pattern.compile(
            "(-?"
                    + "(?:[1-9][0-9]*|0)"
                    + "(?:\\.[0-9]+)?"
                    + ")"
    );

    private static class ParsingComponents {
        final String stringToBeConverted;
        final String delimiterRegex;

        ParsingComponents(String stringToBeConverted, String delimiterRegex) {
            this.stringToBeConverted = stringToBeConverted;
            this.delimiterRegex = delimiterRegex;
        }
    }

    public Parsing(String input) {
        this.input = input;
    }

    public Numbers parsingString() {
        if (input == null || input.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }

        ParsingComponents components = prepareComponents();

        String[] splitString = components.stringToBeConverted.split(components.delimiterRegex, -1);
        List<Double> numbers = validateAndConvertToNumbers(splitString);
        return new Numbers(numbers);
    }

    private List<Double> validateAndConvertToNumbers(String[] splitString) {
        if (Arrays.stream(splitString).anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("구분자는 연속으로 불가");
        }
        if (!(Arrays.stream(splitString)
                .allMatch(string -> STANDARD_NUMBER_PATTERN
                        .matcher(string)
                        .matches()))) {
            throw new IllegalArgumentException("음수부호/소수점 사용 오류 or 구분자 정의 X");
        }

        return Arrays.stream(splitString)
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    private ParsingComponents prepareComponents() {
        String processedInput = input.replace("\\n", "\n");
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(processedInput);

        if (!matcher.find()) {
            return createDefaultComponents();
        }

        return createCustomComponents(matcher);
    }

    private void validateCustomDelimiter(String customDelimiter) {
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("구분자 시그니처 속 문자필요");
        }
        if (customDelimiter.length() >= 2) {
            throw new IllegalArgumentException("구분자는 하나");
        }
        if (Character.isDigit(customDelimiter.charAt(0))) {
            throw new IllegalArgumentException("구분자는 문자만");
        }
    }

    private ParsingComponents createDefaultComponents() {
        String delimiterRegex = "[,:]";
        return new ParsingComponents(input, delimiterRegex);
    }

    private ParsingComponents createCustomComponents(Matcher matcher) {
        String customDelimiter = matcher.group(1);
        String parsableString = matcher.group(2);

        validateCustomDelimiter(customDelimiter);

        String delimiterRegex = "[,:" + customDelimiter + "]";

        return new ParsingComponents(parsableString, delimiterRegex);
    }
}