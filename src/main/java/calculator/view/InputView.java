package calculator.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public static final String REQUEST_ADDITION_INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public String getUserInput() {
        System.out.println(REQUEST_ADDITION_INPUT_MESSAGE);
        return readLine();
    }
}
