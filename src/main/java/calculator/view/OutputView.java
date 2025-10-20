package calculator.view;

public class OutputView {
    private static final String RESULT_FORMAT = "결과 : %d";
    private static final String ERROR_PREFIX = "잘못된 입력입니다: ";

    public void display(int result) {
        System.out.println(String.format(RESULT_FORMAT, result));
    }

    public void displayError(String errorMessage) {
        System.out.println(ERROR_PREFIX + errorMessage);
    }
}
