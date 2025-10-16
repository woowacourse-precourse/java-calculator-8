package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {

    public static final String REST_SEPARATOR = ",";
    public static final String RCOLON_SEPARATOR = ":";
    public static final String SEPARATOR_BEFORE_CUSTOM = "//";
    public static final String SEPARATOR_AFTER_CUSTOM = "\\n";
    public static final String SEPARATOR_AFTER_CUSTOM_FOR_REGEX = "\\\\n";

    public static final String INPUT_INFORMATION = "덧셈할 문자열을 입력해 주세요.";
    public static final String OUTPUT_INFORMATION = "결과 : ";

    public static final String EXCEPTION_WRONG_INPUT_MESSAGE = "잘못된 값을 입력하였습니다.";
    private static final String EXCEPTION_MINUS_NUM_MESSAGE = "음수 값이 포함되어 있습니다.";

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
        return REST_SEPARATOR + "|" + RCOLON_SEPARATOR + "|" + customSeparator;
    }

    public static List<Integer> getInputList(String input, String regex) {
        return Arrays.stream(input.split(regex))
                .map(Integer::parseInt).collect(Collectors.toList());
    }

    public static List<Integer> parseInput() {
        String inputString = Console.readLine();
        List<Integer> inputList;
        String customSeparator = "";
        String regex;

        if (isContainCustomSeparator(inputString)) {
            customSeparator = getCustomSeparator(inputString);
            inputString = getInputStringWithoutCustomSeparator(inputString);
        }

        regex = getRegexString(customSeparator);
        inputList = getInputList(inputString, regex);
        return inputList;
    }

    // TODO: getInputList에 stream 문법으로 검증 끼워넣기
    public static void validateNum(Integer i) {
        if (i < 0) {
            throw new IllegalArgumentException(EXCEPTION_MINUS_NUM_MESSAGE);
        }
    }

    public static int calculate(List<Integer> inputList) {
        return inputList.stream()
                .mapToInt(Integer::intValue).sum();
    }

    public static void main(String[] args) {
        int resultNum;

        System.out.println(INPUT_INFORMATION);
        List<Integer> inputList = parseInput();
        resultNum = calculate(inputList);
        System.out.print(OUTPUT_INFORMATION + resultNum);
    }
}