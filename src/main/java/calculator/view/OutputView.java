package calculator.view;

public class OutputView {

    public static String printOutput(int result) {
        return "결과 : " + result;
    }

    public static String printErrorMessage(String message) {
        return "[ERROR] : " + message;
    }
}
