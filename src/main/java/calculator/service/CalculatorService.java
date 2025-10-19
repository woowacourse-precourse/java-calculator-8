package calculator.service;

import calculator.domin.Number;
import calculator.exception.CalculatorException;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static calculator.valid.CalculatorValidation.*;

public class CalculatorService {

    private static final String ALLOWED_SPECIAL_CHARS = "!@#$%^&*;,`~()_+-={}[]-'.<>|\\]";
    private final Set<String> DEFAULT_DELIMITER = new HashSet<>(Set.of(",", ":"));

    public Integer run(String input) {
        checkNullInput(input);
        Number numberRecord = parse(input);
        return getSum(numberRecord);
    }
    public Number parse(String input) {
        Set<String> finalDelimiters = new HashSet<>(DEFAULT_DELIMITER);
        String numberGroup = input;

        if (checkCustomDelimiter(input)) {
            Pattern customPattern = Pattern.compile("//(.*?)\\\\n(.*)");
            Matcher matcher = customPattern.matcher(input);
            numberGroup = getNumberGroup(finalDelimiters, numberGroup, matcher);
        }

        List<Integer> extractedNumbers = new ArrayList<>();
        extractNumbers(numberGroup, extractedNumbers, finalDelimiters);

        return new Number(List.copyOf(extractedNumbers));
    }

    private String getNumberGroup(Set<String> finalDelimiters, String numberGroup, Matcher matcher) {
        if (matcher.find()) {
            extractCustomDelimiter(matcher.group(1), finalDelimiters);
            numberGroup = matcher.group(2);
        }
        return numberGroup;
    }

    private void extractNumbers(String numberGroup, List<Integer> numbers, Set<String> delimiter) {
        String regex = delimiter.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        String[] numberStrings = numberGroup.split(regex);

        for (String numberString : numberStrings) {
            checkIsNumberString(numbers, numberString);
        }
    }

    private static void checkIsNumberString(List<Integer> numbers, String numberString) {
        if (numberString.isEmpty()) {
            throw new CalculatorException("숫자 이외의 값은 포함될 수 없습니다: " + numberString);
        }
        int number = Integer.parseInt(numberString);
        checkIsNumber(number);
        numbers.add(number);
    }

    public void extractCustomDelimiter(String delimiterGroup, Set<String> delimiter) {

        String[] extractionDelimiters = delimiterGroup.split("");
        for (String exDelimiter : extractionDelimiters) {
            if (!ALLOWED_SPECIAL_CHARS.contains(exDelimiter)) {
                throw new CalculatorException("허용되지 않은 특수문자");
            }
            delimiter.add(exDelimiter);
        }
    }

    private int getSum(Number numberRecord) {
        int total = 0;
        for (Integer number : numberRecord.numbers()) {
            total += number;
        }
        return total;
    }

}
