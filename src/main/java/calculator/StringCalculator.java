package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    //기본 구분자
    private static final String DEFAULT_DELIMITER = "[,:]";
    // //문자\n...
    private static final Pattern CUSTOM_DELIMITER = Pattern.compile("^//(.)\\n(.*)$");
    private static final Pattern POSITIVE_INT = Pattern.compile("^[1-9][0-9]*$");
    private static final String ERROR_MESSAGE = "잘못된 입력입니다.";

    static int splitAndSum(String input) {
        if (input == null || input.isEmpty()) {
            return 0; // 빈 문자열 0 리턴 (F1)
        }

        String[] tokens=tokenize(input);

        long sum=0; // 오버플로우 확인을 위해 long

        for(String token:tokens) {
            String t=safeTrim(token);
            // 빈 토큰/공백 오류 (F4)
            if (t.isEmpty()) {
                throw new IllegalArgumentException(ERROR_MESSAGE);
            }
            // 숫자 형식 검증(양의 정수만 허용) (F4)
            if(!POSITIVE_INT.matcher(t).matches()) {
                throw new IllegalArgumentException(ERROR_MESSAGE);
            }

            final int n;
            try {
                n = Integer.parseInt(t); // 값이 int 범위를 넘으면 NumberFormatException
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ERROR_MESSAGE);
            }
            sum+=n;
            //오버플로우 방지->int 범위 초과 시 예외발생
            if(sum>Integer.MAX_VALUE) {
                throw new IllegalArgumentException(ERROR_MESSAGE);
            }
        }
        return (int) sum;
    }

    private static String[] tokenize(String input) {
        Matcher matcher=CUSTOM_DELIMITER.matcher(input);
        if (matcher.matches()) {
            //커스텀 구분자 지원 (F3)
            String delimiter = Pattern.quote(matcher.group(1));
            String nums= matcher.group(2);

            // 커스텀 구분자에서 내용이 비면 오류
            if (nums == null || nums.isEmpty()) {
                throw new IllegalArgumentException(ERROR_MESSAGE);
            }
            return nums.split(delimiter,-1); //빈 토큰 보존
        } else {
            // 기본 구분자 지원 (F2)
            return input.split(DEFAULT_DELIMITER,-1);
        }
    }

    private static String safeTrim(String s) {
        return s == null ? "" : s.trim();
    }
}
