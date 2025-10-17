package calculator.input;

import calculator.ExceptionGenerator;

import java.util.regex.PatternSyntaxException;

/**
 * <h2>입력 클래스</h2>
 * 구분자와 입력값을 관리하는 도메인 클래스입니다.
 *
 * @param inputString 입력값
 * @param separator   구분자
 * @author Jaeik
 * @since 2025.10.15
 */
public record Input(String inputString, String separator) {

    /**
     * <h3>기본 정적 팩토리 메서드</h3>
     * 기본 구분자를 쓰는 경우의 입력 객체를 반환합니다.
     *
     * @param inputString 입력값
     * @return Input 입력객체
     * @author Jaeik
     * @since 2025.10.15
     */
    public static Input createDefaultInput(String inputString) {
        return new Input(inputString, "[,:]");
    }

    /**
     * <h3>커스텀 정적 팩토리 메서드</h3>
     * 커스텀 구분자를 쓰는 경우의 입력 객체를 반환합니다.
     *
     * @param inputString 입력값
     * @return Input 입력객체
     * @author Jaeik
     * @since 2025.10.15
     */
    public static Input createCustomInput(String inputString, String separator) {
        return new Input(inputString, separator);
    }

    /**
     * <h3>문자열 검증</h3>
     * <p>문자열을 검증합니다.</p>
     * <p>문자레벨에서 음수를 검증합니다.</p>
     *
     * @author Jaeik
     * @since 2025-10-15
     */
    void validateInputPattern() {
        if (inputString.isEmpty()) { // 빈 칸일 경우 0 반환을 위해 예외를 발생시키지 않음
            return;
        }

        if (!inputString.matches("^[0-9." + separator + "\\s]+$")) { // 각 구분자에 따른 입력값 검증
            ExceptionGenerator.throwException("입력이 잘못 되었습니다");
        }
    }

    /**
     * <h3>문자 파싱</h3>
     * 구분자로 입력값을 분해합니다.
     *
     * @return 구분자로 파싱한 String 배열
     * @author Jaeik
     * @since 2025.10.15
     */
    String[] parseStringInput() {
        try {
            return inputString.split(separator); // 각 구분자를 이용해 split
        } catch (PatternSyntaxException e) {
            return ExceptionGenerator.throwException("잘못된 구분자입니다."); // 예외 발생시 ExceptionGenerator에 전달
        }
    }
}
