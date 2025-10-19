package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s = Console.readLine();

        List<String> delimiters = new ArrayList<>(List.of(",", ";"));
        s = checkDelimiters(s, delimiters);

        if (!isValid(s, delimiters)) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }

        System.out.println("결과 : " + calculateSum(s, delimiters));
    }
    private static String checkDelimiters(String s, List<String> delimiters) {
        if (s == null) {
            return null;
        }
        if (s.matches("^//[^\\d]\\\\n.*$")) {
            delimiters.add(s.substring(2, 3));
            return s.substring(5);
        }
        return s;
    }
    private static boolean isValid(String s, List<String> delimiters) {
        if (s == null ) {
            return false;
        }
        if (s.isEmpty()) {
            return true;
        }
        String joined = buildRegex(delimiters);
        String pattern  = "^(?:0|[1-9]\\d*)(?:(?:" + joined + ")(?:0|[1-9]\\d*))*$";
        return s.matches(pattern);
    }
    private static String buildRegex(List<String> delimiters) {
        return delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }
    private static int calculateSum(String s, List<String> delimiters) {
        if (s.isEmpty()) {
            return 0;
        }
        String regex = buildRegex(delimiters);
        String[] nums = s.split(regex);
        return Arrays.stream(nums)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
