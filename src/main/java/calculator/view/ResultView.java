package calculator.view;

import java.math.BigDecimal;

public class ResultView {

    private static final int MAX_DECIMAL_SCALE = 0;

    public static void printResult(BigDecimal result) {
        BigDecimal normalizedResult = result.stripTrailingZeros();

        if (normalizedResult.scale() <= MAX_DECIMAL_SCALE) {
            System.out.printf("결과 : %d", result.toBigInteger());
        } else {
            System.out.printf("결과 : %s", normalizedResult.toPlainString());
        }
    }
}
