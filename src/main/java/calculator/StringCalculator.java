package calculator;

import java.util.Arrays;
import java.util.regex.Pattern;

public class StringCalculator {

    // 기본 구분자: 쉼표(,) 또는 콜론(:)
    private static final String DEFAULT_DELIMS = "[,:]";

    public static int add(String input) {
        // 0) 빈값이면 0
        if (input == null || input.isBlank()) {
            return 0;
        }

        String numbers = input;                 // 실제 숫자 부분
        String delimiterRegex = DEFAULT_DELIMS; // 사용할 구분자 정규식

        // 1) 커스텀 구분자 형식: //<구분자>\n<숫자들>
        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            if (nl < 0) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
            }
            String custom = input.substring(2, nl);          // // 과 \n 사이
            delimiterRegex = DEFAULT_DELIMS + "|" + Pattern.quote(custom);
            numbers = input.substring(nl + 1);                // 개행 뒤부터 숫자들
        }

        // 2) 동적 정규식으로 분리 후 합산
        String[] tokens = numbers.split(delimiterRegex);
        return Arrays.stream(tokens)
                .map(String::trim)
                .mapToInt(Integer::parseInt)  // 예외 처리는 다음 단계에서 강화
                .sum();
    }
}
