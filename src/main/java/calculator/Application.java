package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {

    private static final String REST_SEPARATOR = ",";
    private static final String COLON_SEPARATOR = ":";
    private static final String SEPARATOR_BEFORE_CUSTOM = "//";
    private static final String SEPARATOR_AFTER_CUSTOM = "\\n";
    private static final String SEPARATOR_AFTER_CUSTOM_FOR_REGEX = "\\\\n";

    private static final String INPUT_INFORMATION = "덧셈할 문자열을 입력해 주세요.";
    private static final String OUTPUT_INFORMATION = "결과 : ";

    private static final String EXCEPTION_WRONG_INPUT_MESSAGE = "잘못된 값을 입력하였습니다.";
    private static final String EXCEPTION_MINUS_NUM_MESSAGE = "음수 값이 포함되어 있습니다.";
    private static final String EXCEPTION_NOT_BLANK = "입력은 공백일 수 없습니다.";

    public static boolean isContainCustomSeparator(String input) {
        return input.contains(SEPARATOR_BEFORE_CUSTOM) && input.contains(SEPARATOR_AFTER_CUSTOM);
    }

    public static String getCustomSeparator(String input) {
        return input.split(SEPARATOR_BEFORE_CUSTOM)[1].split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[0];
    }

    public static String getInputStringWithoutCustomSeparator(String input) {
        return input.split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[1];
    }

    public static String getRegexString(String customSeparator) {
        if (customSeparator.isBlank()) {
            return REST_SEPARATOR + "|" + COLON_SEPARATOR;
        }
        return REST_SEPARATOR + "|" + COLON_SEPARATOR + "|" + customSeparator;
    }

    public static List<Integer> getNumbers(String input, String regex) {
        return Arrays.stream(input.split(regex))
                .map(Integer::parseInt).collect(Collectors.toList());
    }

    public static List<Integer> parseNumbers() {
        String input = Console.readLine();
        validateInput(input);

        List<Integer> numbers;
        String customSeparator = "";
        String regex;

        if (isContainCustomSeparator(input)) {
            customSeparator = getCustomSeparator(input);
            input = getInputStringWithoutCustomSeparator(input);
        }

        regex = getRegexString(customSeparator);
        numbers = getNumbers(input, regex);
        return numbers;
    }

    public static void validateInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    // TODO: getNumbers에 stream 문법으로 검증 끼워넣기
    public static void validateNum(Integer i) {
        if (i < 0) {
            throw new IllegalArgumentException(EXCEPTION_MINUS_NUM_MESSAGE);
        }
    }

    public static int calculate(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue).sum();
    }

    public static void main(String[] args) {
        int resultNum;

        System.out.println(INPUT_INFORMATION);
        List<Integer> numbers = parseNumbers();

        resultNum = calculate(numbers);

        System.out.print(OUTPUT_INFORMATION + resultNum);
    }
}