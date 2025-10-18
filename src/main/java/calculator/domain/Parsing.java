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
    private static final Pattern STANDARD_NUMBER_PATTERN = Pattern.compile("(-?[1-9][0-9]*|0)");

    private static class ParsingComponents {
        final String stringToBeConverted;
        final String delimiterRegex;
        final Pattern invalidPattern;

        ParsingComponents(String stringToBeConverted, String delimiterRegex, Pattern invalidPattern) {
            this.stringToBeConverted = stringToBeConverted;
            this.delimiterRegex = delimiterRegex;
            this.invalidPattern = invalidPattern;
        }

        void validate() throws IllegalArgumentException {
            Matcher matcher = invalidPattern.matcher(stringToBeConverted);
            if (matcher.find()) {
                throw new IllegalArgumentException();
            }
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

        components.validate();

        String[] splitString = components.stringToBeConverted.split(components.delimiterRegex);
        List<Integer> numbers = validateAndConvertToNumbers(splitString);
        return new Numbers(numbers);
    }

    private List<Integer> validateAndConvertToNumbers(String[] splitString) {
        if (Arrays.stream(splitString).anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("구분자는 연속으로 불가");
        }
        if (!(Arrays.stream(splitString)
                .allMatch(string -> STANDARD_NUMBER_PATTERN
                        .matcher(string)
                        .matches()))) {
            throw new IllegalArgumentException("음수는 앞에 구분자 필요");
        }

        return Arrays.stream(splitString)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private ParsingComponents prepareComponents() throws IllegalArgumentException {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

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
        String invalidRegex = "[^-0-9,:]";
        Pattern invalidPattern = Pattern.compile(invalidRegex);
        return new ParsingComponents(input, delimiterRegex, invalidPattern);
    }

    private ParsingComponents createCustomComponents(Matcher matcher) {
        String customDelimiter = matcher.group(1);
        String parsableString = matcher.group(2);

        validateCustomDelimiter(customDelimiter);

        String delimiterRegex = "[,:" + customDelimiter + "]";
        String invalidRegex = "[^-0-9,:" + customDelimiter + "]";

        if (customDelimiter.equals("-")) {
            invalidRegex = "[^0-9,:" + customDelimiter + "]";
        }

        Pattern invalidPattern = Pattern.compile(invalidRegex);
        return new ParsingComponents(parsableString, delimiterRegex, invalidPattern);
    }
}