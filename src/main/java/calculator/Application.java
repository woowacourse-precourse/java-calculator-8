package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s = Console.readLine();

        List<String> delimiters = new ArrayList<>(List.of(",", ";"));
        s = checkDelimiters(s, delimiters);
    }
    private static String checkDelimiters(String s, List<String> delimiters) {
        if (s == null) { return null; }
        if (s.matches("^//.{1}\\\\n.*&")) {
            delimiters.add(s.substring(2, 3));
            return s.substring(5);
        }
        return s;
    }
}
