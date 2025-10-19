package calculator.view;

public class Output {
    private final static String RESULT_MESSAGE = "결과 : ";

    public void printResult(int result) {
        System.out.println(RESULT_MESSAGE + result);
    }
}
