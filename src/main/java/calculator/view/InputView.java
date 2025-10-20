package calculator.view;

import camp.nextstep.edu.missionutils.Console;

/**
 * 입력 메시지 출력 및 입력값을 받는 역할을 한다.
 */
public class InputView {
    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";

    public static UserInput startCaclulator() {
        System.out.println(INPUT_PROMPT);
        String rawInput = Console.readLine();
        return new UserInput(rawInput);
    }
}
