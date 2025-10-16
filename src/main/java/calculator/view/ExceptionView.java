package calculator.view;

public class ExceptionView {
    private static final String EXCEPTION_MESSAGE = "[ERROR] ";

    public static void printExceptionOutput(String error) {
        System.out.println(EXCEPTION_MESSAGE + error);
    }
}
