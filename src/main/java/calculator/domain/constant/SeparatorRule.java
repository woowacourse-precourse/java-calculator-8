package calculator.domain.constant;

import java.util.Set;

/**
 * 구분자에 대한 비즈니스 규칙을 정의하는 유틸리티 클래스.
 * <br>
 * 구분자는 문자가 될지 문자열이 될지 모르므로 String으로 선언한다.
 */
public final class SeparatorRule {

    /**
     * 기본 구분자
     */
    public static final Set<String> defaultSeparators = Set.of(",", ":");

    /**
     * 커스텀 구분자의 시작과 끝을 나타내는 문자열
     */
    public static final String CUSTOM_SEPARATOR_START = "\\";
    public static final String CUSTOM_SEPARATOR_END = "\n";

    private SeparatorRule() {
    }
}