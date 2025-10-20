package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringCalculator {

    // 구분자/패턴 상수
    private static final String DEFAULT_DELIMITERS = "(?:,|:)";
    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);
    private static final Pattern DIGITS_ONLY = Pattern.compile("\\d+"); // 숫자 형식 확인용

    // 에러 메시지 상수
    private static final String ERR_NEED_NUMBER = "숫자 입력이 필요합니다.";
    private static final String ERR_EMPTY_TOKEN = "빈 값은 허용되지 않습니다.";
    private static final String ERR_NOT_NUMBER = "숫자 형식이 아닙니다: ";
    private static final String ERR_PARSE_FAIL = "정수 파싱 실패: ";
    private static final String ERR_NON_POSITIVE = "0 또는 음수는 허용되지 않습니다: ";

    private StringCalculator() {
    }

    public static int add(String input) {
        // 빈 문자열 처리
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 테스트 입력 호환: "\\n"을 실제 개행으로 변환
        input = input.replace("\\n", "\n");

        String numbers = input;
        String delimiterRegex = DEFAULT_DELIMITERS;

        // 커스텀 구분자 헤더 인식
        Matcher m = CUSTOM_HEADER.matcher(numbers);
        if (m.matches()) {
            String customDelimiter = m.group(1);    // 1글자 구분자
            numbers = m.group(2);                   // 구분자 헤더 이후 본문
            delimiterRegex = "(?:,|:|" + Pattern.quote(customDelimiter) + ")";
        }

        // 빈 토큰 보존
        String[] tokens = numbers.split(delimiterRegex, -1);

        // 헤더만 있고 숫자 전혀 없는 경우: 예외 (예: "//;\n")
        if (tokens.length == 1 && tokens[0].isEmpty()) {
            throw new IllegalArgumentException(ERR_NEED_NUMBER);
        }

        int sum = 0;

        // 검증
        for (String token : tokens) {
            String trimmed = token.trim();

            // 빈 값/공백만 있는 값 예외 (예: "1,,2", " //;\n ")
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException(ERR_EMPTY_TOKEN);
            }

            // 숫자 형식이 아니면 예외
            if (!DIGITS_ONLY.matcher(trimmed).matches()) {
                throw new IllegalArgumentException(ERR_NOT_NUMBER + trimmed);
            }

            // 0, 음수 금지
            final int value;
            try {
                value = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ERR_PARSE_FAIL + trimmed);
            }

            if (value <= 0) {
                throw new IllegalArgumentException(ERR_NON_POSITIVE + value);
            }

            // 합산
            sum += value;
        }
        return sum;
    }
}
