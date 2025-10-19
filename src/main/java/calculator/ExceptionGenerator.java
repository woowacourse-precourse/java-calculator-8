package calculator;

/**
 * <h2>예외 발생기 클래스</h2>
 * <p>프로젝트 전역의 예외를 중앙에서 관리합니다.</p>
 * <p>모든 예외를 IllegalArgumentException로 발생시킵니다.</p>
 *
 * @author Jaeik
 * @since 2015.10.14
 */
public class ExceptionGenerator extends RuntimeException{

    /**
     * <h3>예외 발생</h3>
     * IllegalArgumentException을 발생시킵니다.
     *
     * @param message 예외 메시지
     * @author Jaeik
     * @since 2025.10.14
     */
    public static <T> T throwException(String message) {
        throw new IllegalArgumentException(message);
    }
}
