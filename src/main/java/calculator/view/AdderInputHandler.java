package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class AdderInputHandler implements InputHandler {

    private static final String INPUT_REQUEST_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    @Override
    public String readInput(String line) {
        System.out.println(INPUT_REQUEST_MESSAGE);
        return Console.readLine();
    }
}
