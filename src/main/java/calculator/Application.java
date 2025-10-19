package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s = Console.readLine();

        List<String> delimiters = new ArrayList<>(List.of(",", ";"));
        s = checkDelimiters(s, delimiters);

        if (!isValid(s, delimiters)) { throw new IllegalArgumentException("입력이 유효하지 않습니다."); }
    }
    private static String checkDelimiters(String s, List<String> delimiters) {
        if (s == null) { return null; }
        if (s.matches("^//.{1}\\\\n.*&")) {
            delimiters.add(s.substring(2, 3));
            return s.substring(5);
        }
        return s;
    }
    private static boolean isValid(String s, List<String> delimiters) {
        if (s == null ) { return false; }
        if (s.isEmpty()) { return true; }
        String pattern = delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
        pattern  = "^(" + pattern + "|\\d+)+$";
        return s.matches(pattern);
    }
}
