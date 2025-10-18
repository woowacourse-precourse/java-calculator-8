package calculator.view;

public class outputView {
    public static void printResult(double result) {
        String formattedResult = formatResult(result);
        System.out.printf("결과 : %s", formattedResult);
    }

    private static String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }
}
