package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    // 커스텀 헤더: //{단일문자}\n(numbers) — CRLF/LF 모두 허용
    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\r?\\n(.*)$", Pattern.DOTALL);
    // 기본 구분자
    private static final String DEFAULT_REGEX = ",|:";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = add(input);
        System.out.println("결과 : " + result);
    }

    /** 문자열 덧셈 계산기 */
    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        Delimiter delimiter = Delimiter.from(input);
        String body = delimiter.stripHeader(input);

        // 연속/말미 구분자 검출 위해 limit=-1
        List<String> tokens = Arrays.asList(body.split(delimiter.regex(), -1));

        int sum = 0;
        for (String raw : tokens) {
            String t = raw.trim(); // 공백/CR 제거
            if (t.isEmpty()) {
                throw new IllegalArgumentException("잘못된 형식(빈 토큰)");
            }
            if (!isAllDigits(t)) {
                throw new IllegalArgumentException("숫자가 아님: " + t);
            }
            int n = Integer.parseInt(t);
            if (n < 0) {
                throw new IllegalArgumentException("음수 금지: " + n);
            }
            sum += n;
        }
        return sum;
    }

    private static boolean isAllDigits(String s) {
        for (int i = 0, len = s.length(); i < len; i++) {
            if (!Character.isDigit(s.charAt(i)))
                return false;
        }
        return true;
    }

    /** 구분자 정책 */
    private static final class Delimiter {
        private final String regex; // split에 사용할 정규식
        private final boolean custom;

        private Delimiter(String regex, boolean custom) {
            this.regex = regex;
            this.custom = custom;
        }

        static Delimiter from(String input) {
            Matcher m = CUSTOM_HEADER.matcher(input);
            if (m.matches()) {
                String d = m.group(1); // 단일 문자
                String quoted = Pattern.quote(d); // 정규식 이스케이프
                // ✅ 커스텀 + 기본 구분자 모두 허용
                return new Delimiter(quoted + "|" + DEFAULT_REGEX, true);
            }
            return new Delimiter(DEFAULT_REGEX, false);
        }

        String stripHeader(String input) {
            if (!custom)
                return input;
            Matcher m = CUSTOM_HEADER.matcher(input);
            if (!m.matches()) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
            }
            return m.group(2);
        }

        String regex() {
            return regex;
        }
    }
}