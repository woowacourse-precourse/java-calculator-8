package calculator.presentation.view;

public class OutputView {

    public static final String RESULT_MESSAGE = "결과 : ";

    public static void printResult(int result) {
        System.out.println(RESULT_MESSAGE + result);
    }
}