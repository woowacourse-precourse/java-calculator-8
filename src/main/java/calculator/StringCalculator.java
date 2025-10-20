package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringCalculator {

    // 기존 "[,:]" 대신, 혼합 사용을 만들기 쉬운 non-capturing 그룹으로 변경
    private static final String DEFAULT_DELIMITERS = "(?:,|:)";
    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);
    private static final Pattern DIGITS_ONLY = Pattern.compile("\\d+"); // 숫자 형식 확인용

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
            delimiterRegex = Pattern.quote(customDelimiter);
        }

        // 빈 토큰 보존
        String[] tokens = numbers.split(delimiterRegex, -1);

        // 헤더만 있고 숫자 전혀 없는 경우: 예외 (예: "//;\n")
        if (tokens.length == 1 && tokens[0].isEmpty()) {
            throw new IllegalArgumentException("숫자 입력이 필요합니다.");
        }

        int sum = 0;

        // 검증
        for (String token : tokens) {
            String trimmed = token.trim();

            // 빈 값/공백만 있는 값 예외 (예: "1,,2", " //;\n ")
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
            }

            // 숫자 형식이 아니면 예외
            if (!DIGITS_ONLY.matcher(trimmed).matches()) {
                throw new IllegalArgumentException("숫자 형식이 아닙니다: " + trimmed);
            }

            // 0, 음수 금지
            int value;
            try {
                value = Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("정수 파싱 실패: " + trimmed);
            }
            if (value <= 0) {
                throw new IllegalArgumentException("0 또는 음수는 허용되지 않습니다: " + value);
            }

            // 합산
            sum += value;
        }

        return sum;
    }
}
