package calculator.application;

import java.util.*;
import java.util.regex.*;

public class Calculator {

    private static final String REGEX = "//(.)\n(.*)";
    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final String ILLEGAL_ARGUMENT_EXCEPTION_CONTENT = "구분자와 양수만 입력 가능합니다.";

    public static int sum(String input) {
        List<Integer> numbers = createNumbers(input);
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static List<Integer> createNumbers(String input) {
        input = input.replace("\\n", "\n");
        Matcher matcher = Pattern.compile(REGEX, Pattern.DOTALL).matcher(input);

        String delimiters = DEFAULT_DELIMITERS;
        String inputNumbers = input;

        if (matcher.matches()) {
            delimiters += "|" + Pattern.quote(matcher.group(1));
            inputNumbers = matcher.group(2);
        }

        return parseNumbers(inputNumbers, delimiters);
    }

    private static List<Integer> parseNumbers(String inputNumbers, String delimiters) {
        List<Integer> result = new ArrayList<>();
        for (String token : inputNumbers.split(delimiters)) {
            try {
                if (Objects.equals(token, "")) {
                    continue;
                }
                result.add(Integer.parseInt(token));
                if (result.getLast() <= 0) {
                    throw new IllegalArgumentException(ILLEGAL_ARGUMENT_EXCEPTION_CONTENT);
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ILLEGAL_ARGUMENT_EXCEPTION_CONTENT);
            }
        }
        return result;
    }
}
