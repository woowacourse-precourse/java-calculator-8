package calculator.view;

public class OutputView {

    private static final String SUCCESS_MESSAGE = "결과 : ";
    private static final String ERROR_MESSAGE = "결과를 계산할 수 없습니다.";

    public void printResultMessage(Integer result) {
        if (result != null) {
            printSuccessMessage(result);
        } else {
            printErrorMessage();
        }
    }

    private void printSuccessMessage(int result) {
        System.out.println(SUCCESS_MESSAGE + result);
    }

    private void printErrorMessage() {
        System.out.println(ERROR_MESSAGE);
    }
}
