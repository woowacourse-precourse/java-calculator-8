package calculator.view;

/**
 * 계산기 애플리케이션의 입출력 처리에 대한 계약(contract)을 정의하는 인터페이스.
 * <p>
 * 이 인터페이스의 구현체는 특정 방식(예: 콘솔)으로 입출력을
 * 수행할 책임을 가진다.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.15
 */
public interface IOHandler {
    String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    String RESULT_MESSAGE_PREFIX = "결과 : ";
    /**
     * 사용자로부터 입력을 읽어들인다.
     *
     * @return 사용자가 입력한 문자열
     */
    String readInput();

    /**
     * 최종 계산 결과를 출력한다.
     *
     * @param result 출력할 최종 계산 결과
     */
    void printResult(int result);
}