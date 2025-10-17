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
}
