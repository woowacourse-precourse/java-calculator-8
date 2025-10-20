package calculator;

public class OutputWriter {

    private static final String RESULT_PREFIX = "결과 : ";

    public void printResult(double result) {

        if (result % 1 == 0) {
            System.out.println(RESULT_PREFIX + (int) result);
        } else {
            System.out.println(RESULT_PREFIX + result);
        }
    }
}