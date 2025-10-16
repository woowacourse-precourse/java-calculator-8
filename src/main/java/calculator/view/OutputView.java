package calculator.view;

public class OutputView {
    private static final String REQUEST_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    private static final String RESULT_MESSAGE = "결과 : %d%n";
    public void printRequestMessage() {
        System.out.println(REQUEST_MESSAGE);
    }

    public void printResult(long result) {
        System.out.printf(RESULT_MESSAGE, result);
    }
}
