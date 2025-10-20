package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    private static final String DEFAULT_DELIMITERS_REGEX = ",|:";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = splitAndSum(input);
        System.out.println("결과 : " + result);
    }

    static int splitAndSum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] parsed = parse(input);        // 구분자/본문 분리
        String[] tokens = tokenize(parsed[0], parsed[1]);  // 숫자 토큰화
        return sum(tokens);                    // 합산
    }

    // 입력 파싱
    private static String[] parse(String input) {
        Matcher m = Pattern.compile("//(.*?)\\\\n(.*)", Pattern.DOTALL).matcher(input);
        if (m.matches()) {
            String customRaw = m.group(1);
            if (customRaw.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }
            String delimiter = DEFAULT_DELIMITERS_REGEX + "|" + Pattern.quote(customRaw);
            String body = m.group(2);
            return new String[] { delimiter, body };
        }
        return new String[] { DEFAULT_DELIMITERS_REGEX, input };
    }

    // 구분자 기준으로 본문을 쪼갬
    private static String[] tokenize(String delimiterRegex, String body) {
        String[] parts = body.split(delimiterRegex, -1);
        for (String p : parts) {
            if (p == null || p.isEmpty()) {
                throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
            }
        }
        return parts;
    }

    // 토큰을 숫자로 변환하고 합산
    private static int sum(String[] tokens) {
        int total = 0;
        for (String t : tokens) {
            int n = parsePositiveInt(t);
            total += n;
        }
        return total;
    }

    // 숫자 변환 + 검증
    private static int parsePositiveInt(String s) {
        if (s == null) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }

        if (s.isEmpty()) { // ex) "1,,2"
            throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
        }

        if (!s.matches("\\d+")) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + s);
        }

        int n;
        try {
            n = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수 범위를 벗어났습니다: " + s);
        }

        return n;
    }
}