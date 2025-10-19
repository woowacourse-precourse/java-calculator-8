package calculator.model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 유스케이스. 비즈니스 로직.
 */
public class StringAddCalculator {

    // 정규식 패턴
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.)(?:\\n|\\\\n)(.*)$");
    private static final String DEFAULT_DELIMS = "[,:]"; // 기본 구분자 (delimiters)
    /**
     * 문자열 덧셈 계산기
     * - 입력된 문자열에서 숫자를 추출하여 합산
     * - 기본 구분자: 쉼표(,) 또는 콜론(:)
     * - 커스텀 구분자: //{구분자}\n 형식
     */
    public static int add(String input) {
        // 빈 문자열 처리
        if (input == null || input.isBlank()) return 0;

        Matcher matcher = CUSTOM_PATTERN.matcher(input);    // 입력이 커스텀 구분자 형식인지 확인하기 위한 matcher
        String splitRegex = DEFAULT_DELIMS;
        String numbersPart = input;

        // 커스텀 구분자가 존재할 경우, 정규식으로 호출
        if (matcher.matches()) {
            // 그룹 1: 구분자 문자
            String customDelimiter = matcher.group(1);
            numbersPart = matcher.group(2);
            // 기본구분자 + 커스텀 구분자
            splitRegex = DEFAULT_DELIMS+ "|" + Pattern.quote(customDelimiter);
        }

        // 구분자 기준 문자열 분리
        String[] tokens = numbersPart.split(splitRegex);
        int sum = 0;

        // 각 토큰 유효성 검증 및 합산
        for (String token : tokens) {
            int number;
            number = validateToken(token);
            sum += number;
        }

        return sum;
    }

    /**
     * 토믄의 유효성을 검사하는 메서드
     */
    private static int validateToken(String token) {
        int number;
        if (token.isBlank()) throw new IllegalArgumentException("빈 값이 있습니다.");

        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }

        if (number < 0) throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);

        return number;
    }


}
