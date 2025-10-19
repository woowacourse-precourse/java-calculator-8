package calculator.view;

import camp.nextstep.edu.missionutils.Console;

/**
 * 콘솔 입출력 담당.
 */
public class ConsoleView {
    private static final String PROMPT = "덧셈할 문자열을 입력해 주세요.";

    public String readInput() {
        System.out.println(PROMPT);
        return Console.readLine();
    }
}
