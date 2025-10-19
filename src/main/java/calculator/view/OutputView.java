package calculator.view;

/**
 * 콘솔에 숫자들의 합계를 출력하는 클래스입니다.
 * 합계가 정수로 딱 떨어진다면, 정수 포맷으로 포맷 후, 출력을 진행합니다.
 */
public class OutputView {
    private static final String OUTPUT_PROMPT = "결과 : ";

    /**
     * 결과값을 포맷에 맞추어 출력합니다.
     * 정수 또는 실수 형식의 결과값이 출력될 수 있습니다.
     *
     * @param result 포맷팅할 원본 합계
     */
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
