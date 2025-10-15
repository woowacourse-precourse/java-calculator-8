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

    public static String CUSTOM_SEPARATOR;

    public static final String INPUT_INFORMATION = "덧셈할 문자열을 입력해 주세요.";
    public static final String OUTPUT_INFORMATION = "결과 : ";

    public static final String EXCEPTION_WRONG_INPUT_MESSAGE = "잘못된 값을 입력하였습니다.";
    private static final String EXCEPTION_MINUS_NUM_MESSAGE = "음수 값이 포함되어 있습니다.";

    public static boolean isContainCustomSeparator(String input) {
        return input.contains(SEPARATOR_BEFORE_CUSTOM) && input.contains(SEPARATOR_AFTER_CUSTOM);
    }

    public static List<Integer> parseInput() {
        String inputString = Console.readLine();
        List<Integer> inputList;
        String regexString;

        if (isContainCustomSeparator(inputString)) {
            CUSTOM_SEPARATOR = inputString.split(SEPARATOR_BEFORE_CUSTOM)[1].split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[0];
            inputString = inputString.split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[1];
        }

        regexString = REST_SEPARATOR + "|" + RCOLON_SEPARATOR + "|" + CUSTOM_SEPARATOR;
        inputList = Arrays.stream(inputString.split(regexString))
                .map(Integer::parseInt).collect(Collectors.toList());
        return inputList;
    }

    public static void validateNum(Integer i) {
        if (i < 0) {
            throw new IllegalArgumentException(EXCEPTION_MINUS_NUM_MESSAGE);
        }
    }

    public static int calculate(List<Integer> inputList) {
        int sum = 0;
        for (Integer i : inputList) {
            validateNum(i);
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int resultNum;

        System.out.println(INPUT_INFORMATION);
        List<Integer> inputList = parseInput();
        resultNum = calculate(inputList);
        System.out.print(OUTPUT_INFORMATION + resultNum);
    }
}