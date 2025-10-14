package calculator.view;

public class OutputView {

    private static final String RESULT_OUTPUT = "결과 : ";

    public static void printCalculationResult(final int result) {
        System.out.println(RESULT_OUTPUT + result);
    }
}
