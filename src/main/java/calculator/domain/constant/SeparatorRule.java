package calculator.domain.constant;

import java.util.Set;

/**
 * 문자열 계산기에서 사용하는 구분자 규칙을 정의하는 유틸리티 클래스.
 */
public final class SeparatorRule {

    /**
     * 기본 구분자
     */
    public static final Set<String> DEFAULT_SEPARATORS = Set.of(",", ":");

    /**
     * 커스텀 구분자 선언 시작 토큰
     */
    public static final String CUSTOM_SEPARATOR_START = "//";

    /**
     * 커스텀 구분자 선언 종료 토큰
     */
    public static final String CUSTOM_SEPARATOR_END = "\\n";

    private SeparatorRule() {
    }
}