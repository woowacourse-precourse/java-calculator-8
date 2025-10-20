package calculator.validator;

/**
 * 문자열 계산기에서 입력 문자열의 구분자(delimiter) 형식을 검증하는 유틸리티 클래스입니다.
 * <p>
 * 사용자가 입력한 문자열이 기본 구분자(쉼표(,) 또는 콜론(:)) 형식인지,
 * 혹은 커스텀 구분자("//<구분자>\n<숫자들>") 형식인지를 확인합니다.
 * </p>
 *<p>
 *
 *</p>
 * <b>검증 규칙</b>
 * <ul>
 *     <li><b>기본 구분자 형식:</b> {@code [0-9]+([,:][0-9]+)*}</li>
 *     <li><b>커스텀 구분자 형식:</b> {@code //[delimiter]\n[숫자들]}</li>
 * </ul>
 *
 */

public class DelimiterValidator {

    //커스텀 구분자 형식("//<구분자>\n<숫자들>")이 올바른지 검증합니다.
    public void validateCustomDelimiterFormat(String input) {

        if (!input.matches("//.+\\n[0-9].*")) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }
    }

    //기본 구분자(쉼표 또는 콜론)를 사용하는 입력 문자열의 형식이 올바른지 검증합니다.
    public void validateDefaultDelimiterFormat(String input) {
        // 숫자([,|:]숫자)*
        if (!input.matches("[0-9]+([,:][0-9]+)*")) {
            throw new IllegalArgumentException("잘못된 기본 구분자 형식입니다.");
        }
    }
}
