package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Set;
import java.util.HashSet;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();

        if (input.isEmpty()) throw new IllegalArgumentException();

        int num = 0;
        int result = 0;
        Set<Character> sep = new HashSet<>(Set.of(',', ':'));

        if (input.startsWith("//")) {
            int idx = input.indexOf("\\n");

            if (idx != 3) throw new IllegalArgumentException();

            char custom = input.charAt(2);
            sep.clear();
            sep.add(custom);
            input = input.substring(idx + 2);
        }

        int n = input.length();

        for (int i = 0; i < n; ++i) {
            char c = input.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + Character.getNumericValue(c);
            } else if (sep.contains(c)) {
                result += num;
                num = 0;
            } else {
                throw new IllegalArgumentException();
            }
        }

        result += num;

        System.out.println("결과 : " + result);
    }
}
