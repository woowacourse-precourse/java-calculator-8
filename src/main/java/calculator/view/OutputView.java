package calculator.view;

/**
 * 출력을 담당한다.
 */
public class OutputView {

    private OutputView() {}

    /**
     * 계산 결과 출력한다.
     *
     * @param result 더하기 결과
     * */
    public static void printNum(int result) {
        System.out.println("결과 : " + result);
    }

    /**
     * 에러 메세지를 출력합니다.
     *
     * @param message 에러 메세지
     * */
    public static void printError(String message) {
        System.out.println("[에러] " + message);
        System.out.println("프로그램을 종료합니다.");
    }
}
