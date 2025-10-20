package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Application {

    private static final String INPUT_PREFIX = "덧셈할 문자열을 입력해 주세요.";
    private static final Pattern ARGUMENT_VALIDATION_REGEX = Pattern.compile("^\\d+|^/");

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        start();
    }

    public static void start() {
        while (true) {
            String input = getUserInput();
            List<Integer> extractedIntegers = extractNumbers(input);
            int result = addAllNumbers(extractedIntegers);
            printAllAddedResult(result);
            break;
        }
    }

    // Input
    public static String getUserInput() {
        System.out.println(INPUT_PREFIX);
        return Console.readLine();
    }

    // Output
    public static void printAllAddedResult(int result) {
        System.out.println("결과 : " + result);
    }

    // Extractor
    public static List<Integer> extractNumbers(String input) {
        List<Integer> integers = new ArrayList<>();

        if (input.isEmpty()) {
            return null;
        }

        validateIllegalArgument(input);

        if (input.contains("//") && input.contains("\\n")) {
            String[] tokens = input.split("//|\\\\n");
            String delimiter = tokens[1];
            String[] numberTokens = tokens[2].split(delimiter);

            for (String numberToken : numberTokens) {
                integers.add(Integer.parseInt(numberToken));
            }
            validateNegativeNumber(integers);
            return integers;
        }

        String[] tokens = input.split("[,:]+");
        for (String token : tokens) {
            integers.add(Integer.parseInt(token));
        }
        validateNegativeNumber(integers);
        return integers;
    }

    private static void validateNegativeNumber(List<Integer> integers) {
        if (integers.isEmpty()) {
            return;
        }

        for (Integer integer : integers) {
            if (integer < 0) {
                throw new IllegalArgumentException("[ERROR] 값이 0보다 작습니다 !!");
            }
        }
    }

    private static void validateIllegalArgument(String input) {
        if (input.isEmpty()) {
            return;
        }

        if (ARGUMENT_VALIDATION_REGEX.matcher(input).matches()) {
            throw new IllegalArgumentException("[ERROR] 입력 형식이 맞지 않습니다.");
        }
    }

    // Adder
    public static int addAllNumbers(List<Integer> integers) {
        int result = 0;

        for (Integer integer : integers) {
            result += integer;
        }

        return result;
    }
}
