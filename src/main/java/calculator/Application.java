package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = add(input);
        System.out.println("결과 : " + result);
    }

    static int add(String raw) {
        if (raw == null || raw.isBlank()) {
            return 0;
        }

        // 테스트에서 "\\n"으로 들어오는 케이스 보정 + 앞뒤 공백 제거
        String input = raw.replace("\\n", "\n").trim();

        String delimiterRegex = "[,:]";
        String numbersPart = input;

        // 커스텀 구분자 처리: //<char>\n<numbers>
        if (input.startsWith("//")) {
            int newlineIdx = input.indexOf('\n');
            if (newlineIdx < 0) {
                throw new IllegalArgumentException("커스텀 구분자 선언 뒤에 줄바꿈이 필요합니다.");
            }
            String custom = input.substring(2, newlineIdx);
            if (custom.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
            }
            String escaped = Pattern.quote(custom);
            delimiterRegex = delimiterRegex + "|" + escaped;
            numbersPart = input.substring(newlineIdx + 1);
        }

        if (numbersPart.isBlank()) {
            return 0;
        }

        String[] tokens = numbersPart.split(delimiterRegex, -1); // 빈 토큰 유지
        int sum = 0;
        for (String token : tokens) {
            if (token.isBlank()) {
                throw new IllegalArgumentException("잘못된 숫자 토큰이 있습니다.");
            }
            if (!token.matches("\\d+")) {
                throw new IllegalArgumentException("숫자만 입력할 수 있습니다.");
            }
            int n = Integer.parseInt(token);
            if (n < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
            sum += n;
        }
        return sum;
    }
}
