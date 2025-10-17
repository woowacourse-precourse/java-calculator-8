package calculator;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleHandler {

    private final static String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";

    public void executeConsole() {
        System.out.println(INPUT_PROMPT);
        String inputString = Console.readLine();
    }
}
