package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String PROMPT_ADDITION_INPUT = "덧셈할 문자열을 입력해 주세요.";

    public static String readCalculator() {
        System.out.println(PROMPT_ADDITION_INPUT);
        return Console.readLine();
    }
}
