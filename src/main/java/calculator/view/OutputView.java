package calculator.view;

public class OutputView {

    private static final String OUTPUT_MESSAGE = "결과";
    private static final String OUTPUT_FORMAT = "%s : %d";

    private OutputView() {

    }

    public static void printResult(long result) {
        System.out.println(buildResult(result));
    }

    private static String buildResult(long result) {
        return String.format(OUTPUT_FORMAT, OUTPUT_MESSAGE, result);
    }
}
