package calculator.view;

public class OutputView {

    private static final String RESULT_OUTPUT = "결과 : ";

    public static void printCalculationResult(final Number result) {
        final double value = result.doubleValue();

        if (value == result.intValue()) {
            System.out.println(RESULT_OUTPUT + result.intValue());
            return;
        }

        System.out.println(RESULT_OUTPUT + value);
    }
}
