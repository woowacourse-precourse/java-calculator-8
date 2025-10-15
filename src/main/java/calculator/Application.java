package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {

    public static final String REST_SEPARATOR = ",";
    public static final String RCOLON_SEPARATOR = ";";
    public static final String SEPARATOR_BEFORE_CUSTOM = "//";
    public static final String SEPARATOR_AFTER_CUSTOM = "\\n";
    public static final String SEPARATOR_AFTER_CUSTOM_FOR_REGEX = "\\\\n";

    public static String CUSTOM_SEPARATOR;
    public static int INITIAL_VALUE = 0;

    public static final String INPUT_INFORMATION = "덧셈할 문자열을 입력해 주세요.";
    public static final String OUTPUT_INFORMATION = "결과 : ";

    public static final String EXCEPTION_MESSAGE = "잘못된 값을 입력하였습니다.";
    public static final String EXCEPTION_MESSAGE2 = "커스텀 구분자 추출 오류";

    public static List<Integer> parseInput() {
        String inputString = Console.readLine();
        List<Integer> inputList;
        String regexString;

        if (inputString.contains(SEPARATOR_BEFORE_CUSTOM) && inputString.contains(SEPARATOR_AFTER_CUSTOM)) {
            CUSTOM_SEPARATOR = inputString.split(SEPARATOR_BEFORE_CUSTOM)[1].split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[0];
            inputString = inputString.split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[1];
        }

        regexString = REST_SEPARATOR + "|" + RCOLON_SEPARATOR + "|" + CUSTOM_SEPARATOR;
        inputList = Arrays.stream(inputString.split(regexString))
                .map(Integer::parseInt).collect(Collectors.toList());
        return inputList;
    }

    public static int calculate(List<Integer> inputList) {
        int sum = 0;
        for (Integer i : inputList) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int resultNum = INITIAL_VALUE;

        System.out.println(INPUT_INFORMATION);
        List<Integer> inputList = parseInput();
        resultNum = calculate(inputList);
        System.out.print(OUTPUT_INFORMATION + resultNum);
    }
}