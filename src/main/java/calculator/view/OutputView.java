package calculator.view;

public class OutputView {
    private static final String OUTPUT_PROMPT = "결과 : ";

    public static void printResult(double result) {
        String formattedResult = formatResult(result);
        System.out.println(OUTPUT_PROMPT + formattedResult);
    }

    private static String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }
}
