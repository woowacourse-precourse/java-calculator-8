package calculator;

import java.math.BigInteger;

public class OutputView {
    private static final String REQUEST_EXPRESSION_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    private static final String PRINT_RESULT_MESSAGE = "결과 : ";

    public void requestExpression() {
        System.out.println(REQUEST_EXPRESSION_MESSAGE);
    }

    public void printResult(BigInteger result) {
        System.out.print(PRINT_RESULT_MESSAGE);
        System.out.println(result);
    }
}
