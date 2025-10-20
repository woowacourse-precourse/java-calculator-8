package calculator.parser;

import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_END;
import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_START;
import static calculator.domain.constant.SeparatorRule.DEFAULT_SEPARATORS;

import calculator.util.StringUtil;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 문자열에서 숫자를 분리하기 위한 구분자 파싱 유틸리티 클래스.
 * <p>
 * 기본 구분자는 쉼표(,)와 콜론(:)이며, {@code //커스텀구분자\n} 형식으로 커스텀 구분자를 지정할 수 있습니다.
 * </p>
 *
 * <p>예시:</p>
 * <pre>
 * SeparatorParser.parseTokens("1,2:3");       // ["1", "2", "3"]
 * SeparatorParser.parseTokens("//;\n1;2;3");  // ["1", "2", "3"]
 * </pre>
 *
 * <p>예외 상황:</p>
 * <ul>
 *   <li>커스텀 구분자 형식이 잘못된 경우 {@link IllegalArgumentException}</li>
 * </ul>
 */
public final class SeparatorParser {

    // 유틸리티 클래스 인스턴스화 방지
    private SeparatorParser() {
    }

    /**
     * 입력 문자열을 구분자를 기준으로 분리하여 토큰 리스트를 반환합니다.
     *
     * @param input 입력 문자열
     * @return 구분자로 분리된 문자열 리스트 (빈 문자열은 제거)
     * @throws IllegalArgumentException 커스텀 구분자 형식이 잘못된 경우
     */
    public static List<String> parseTokens(String input) {
        if (!StringUtil.hasText(input)) {
            return List.of();
        }

        Set<String> separators = new HashSet<>(DEFAULT_SEPARATORS);
        SeparatorParsingResult result = extractSeparators(input);
        result.customSeparator().ifPresent(separators::add);

        return splitBySeparators(result.remaining(), separators);
    }

    /**
     * 커스텀 구분자가 선언되어 있는지 검사하고, 존재하면 이를 추출합니다.
     *
     * @param input 입력 문자열
     * @return 남은 본문 문자열과 커스텀 구분자(Optional)
     * @throws IllegalArgumentException 커스텀 구분자 형식 오류 시
     */
    private static SeparatorParsingResult extractSeparators(String input) {
        if (!input.startsWith(CUSTOM_SEPARATOR_START)) {
            return new SeparatorParsingResult(input, Optional.empty());
        }

        int endIndex = input.indexOf(CUSTOM_SEPARATOR_END);
        if (endIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자를 인식할 수 없습니다: " + input);
        }

        String customSeparator = input.substring(CUSTOM_SEPARATOR_START.length(), endIndex);
        String remaining = input.substring(endIndex + CUSTOM_SEPARATOR_END.length());

        return new SeparatorParsingResult(
                remaining,
                customSeparator.isEmpty() ? Optional.empty() : Optional.of(customSeparator)
        );
    }

    /**
     * 지정된 구분자들을 기준으로 문자열을 분리합니다.
     *
     * @param str        분리할 문자열
     * @param separators 구분자 집합
     * @return 분리된 문자열 리스트 (빈 문자열 제거)
     */
    private static List<String> splitBySeparators(String str, Set<String> separators) {
        String[] tokens = str.split(getRegex(separators));
        return Arrays.stream(tokens)
                .filter(StringUtil::hasText)
                .toList();
    }

    private static String getRegex(Set<String> separators) {
        return String.join("|", separators.stream()
                .map(Pattern::quote) // 정규식 특수 문자 이스케이프 처리
                .toList());
    }

    /**
     * 구분자 파싱 결과를 표현하는 불변 데이터 객체.
     *
     * @param remaining       구분자 추출 후 남은 문자열
     * @param customSeparator 커스텀 구분자(Optional)
     */
    private record SeparatorParsingResult(String remaining, Optional<String> customSeparator) {
    }
}