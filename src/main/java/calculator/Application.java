package calculator;
import camp.nextstep.edu.missionutils.Console;

/**
 * <h2>문자열 덧셈 계산기</h2>
 * 문자열의 숫자를 추출해서 더합니다.
 *
 * @author Jaeik
 * @since 2025.10.14
 */
public class Application {

    /**
     * <h3>메인 함수</h3>
     * 문자열 덧셈 계산기를 실행합니다.
     *
     * @param args 명령줄 인자
     * @author Jaeik
     * @since 2025.10.14
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputExpression = readInputString();
    }

    /**
     * <h3>입력 함수</h3>
     * 사용자가 입력한 문자열을 입력받는 기능을 담당합니다.
     *
     * @return 사용자의 입력 값
     * @author Jaeik
     * @since 2025.10.14
     */
    private static String readInputString() {
        return Console.readLine();
    }
}
