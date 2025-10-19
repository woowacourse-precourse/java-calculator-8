package calculator;

import camp.nextstep.edu.missionutils.Console;

public final class ConsoleView {

    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";
    private static final String RESULT_FORMAT = "결과 : %d";

    private ConsoleView() {}

    static String readExpression() {
        System.out.println(INPUT_PROMPT);
        return Console.readLine();
    }

    static void printResult(int sum) {
        System.out.println(String.format(RESULT_FORMAT, sum));
    }
}
