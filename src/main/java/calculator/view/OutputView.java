package calculator.view;

public class OutputView {
    public static final String RESULT_VALUE_MESSAGE = "결과 : ";

    public static void printResult(int result) {
        System.out.println(RESULT_VALUE_MESSAGE + result);
    }
}
