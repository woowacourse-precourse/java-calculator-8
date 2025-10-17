package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 구분자 파서 유틸 클래스
 */
public final class DelimiterParser {

    private DelimiterParser() {}; 

    // 커스텀 구분자 상수
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\\R(.*)", Pattern.DOTALL);

    public static String[] split(String input) {

        // 입력값이 없거나 비어있으면 0번째 문자 반환
        if (input == null || input.isBlank())
            return new String[0];

        // Pattern.compile(...)로 만든 패턴의 매칭 결과를 관리
        Matcher matcher = CUSTOM_PATTERN.matcher(input);

        if (matcher.matches()) {
            String delimiter = matcher.group(1);
            String numbers = matcher.group(2);
            // 정규 구분자 혹은("|"가 OR의 의미) 커스텀 구분자일 경우 split() 메서드 결과물을 반환
            return numbers.split("[,:]|" + Pattern.quote(delimiter));
        }
        return input.split("[,:]");

    }

    
    
}
