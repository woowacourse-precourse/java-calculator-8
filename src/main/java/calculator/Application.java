package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if (input != null) input = input.replace("\\n", "\n");

        int result = StringAddCalculator.add(input);
        System.out.println("결과 : " + result);
    }

    // 내부 클래스 추가
    static class StringAddCalculator {
        private static final Pattern DEFAULT_DELIM = Pattern.compile("[,:]");
        private static final String CUSTOM_PREFIX = "//";
        private static final char NEWLINE = '\n';

        public static int add(String input) {
            if (input == null || input.isEmpty()) return 0;

            String numbers = input;
            Pattern splitter = DEFAULT_DELIM;

            if (input.startsWith(CUSTOM_PREFIX)) {
                int idx = input.indexOf(NEWLINE);
                if (idx < 0) throw new IllegalArgumentException("커스텀 구분자 형식 오류");
                String delim = input.substring(CUSTOM_PREFIX.length(), idx);
                if (delim.isEmpty()) throw new IllegalArgumentException("커스텀 구분자가 비어 있음");
                splitter = Pattern.compile(Pattern.quote(delim));
                numbers = input.substring(idx + 1);
            }

            String[] tokens = splitter.split(numbers, -1);
            int sum = 0;
            for (String token : tokens) {
                String t = token.trim();
                if (t.isEmpty()) throw new IllegalArgumentException("빈 숫자 토큰");
                int num = parsePositiveInt(t);
                sum += num;
            }
            return sum;
        }

        private static int parsePositiveInt(String token) {
            if (!token.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("숫자 아님: " + token);
            }
            int n = Integer.parseInt(token);
            if (n <= 0) throw new IllegalArgumentException("양수만 허용: " + token);
            return n;
        }
    }
}
