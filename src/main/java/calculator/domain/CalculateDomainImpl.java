package calculator.domain;

import java.util.Arrays;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {
    // 기본 구분자를 상수로 정의합니다.
    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";
    // 커스텀 구분자 관련 상수를 정의합니다.
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final char CUSTOM_DELIMITER_SUFFIX = '\n';

    @Override
    public int calculate(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        // 1. 코드를 리팩토링하여 가독성을 높였습니다.
        //    문자열을 분리하는 책임과, 분리된 숫자들을 더하는 책임을 별도의 메서드로 분리했습니다.
        String[] tokens = splitString(text);
        return sumTokens(tokens);
    }

    /**
     * 입력된 문자열을 규칙에 따라 토큰으로 분리합니다.
     *
     * @param text 입력 문자열
     * @return 분리된 숫자 문자열 배열
     */
    private String[] splitString(String text) {
        // 커스텀 구분자 형식을 사용하는 경우
        if (text.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int newlineIndex = text.indexOf(CUSTOM_DELIMITER_SUFFIX);
            if (newlineIndex != -1) {
                // 2. [핵심 수정] 버그 수정: '\n' (개행 문자)만 찾도록 수정했습니다.
                // 기존 코드에서는 "\\n" (문자열)과 '\n' (개행 문자)를 모두 찾으려고 시도하여 로직이 복잡하고 오류 가능성이 있었습니다.
                // 요구사항의 "\n"는 실제 개행 문자를 의미하므로, 이에 대한 처리만 남겨 로직을 명확하게 수정했습니다.
                String customDelimiter = text.substring(CUSTOM_DELIMITER_PREFIX.length(), newlineIndex);
                String numbersPart = text.substring(newlineIndex + 1);

                return numbersPart.split(Pattern.quote(customDelimiter));
            }
        }
        // 기본 구분자(',' 또는 ':')를 사용하는 경우
        return text.split(DEFAULT_DELIMITER_REGEX);
    }

    /**
     * 문자열 배열을 양의 정수로 변환하여 합계를 구합니다.
     *
     * @param tokens 숫자 문자열 배열
     * @return 계산된 합계
     */
    private int sumTokens(String[] tokens) {
        // 3. [코드 개선] 중복 코드를 제거했습니다.
        // 기존 코드에서는 기본 구분자와 커스텀 구분자 처리 로직 양쪽에 숫자 변환 및 합산 코드가 중복되었습니다.
        // 'parsePositiveInt' 헬퍼 메서드를 만들어 중복을 제거하고 코드를 더 간결하게 만들었습니다.
        return Arrays.stream(tokens)
                .mapToInt(this::parsePositiveInt)
                .sum();
    }

    /**
     * 문자열 하나를 양의 정수로 변환합니다. 음수이거나 숫자가 아니면 예외를 발생시킵니다.
     *
     * @param s 변환할 문자열
     * @return 변환된 양의 정수
     * @throws IllegalArgumentException 음수이거나 숫자가 아닌 경우
     */
    private int parsePositiveInt(String s) {
        try {
            int number = Integer.parseInt(s);
            if (number < 0) {
                // 예외 메시지를 더 명확하게 수정했습니다.
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return number;
        } catch (NumberFormatException e) {
            // "1,,2" 처럼 비어있는 값이 들어오는 경우도 이 예외에 해당됩니다.
            throw new IllegalArgumentException("입력값은 숫자여야 합니다.");
        }
    }
}
