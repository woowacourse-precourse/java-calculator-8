package calculator.view;


import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String REQUEST_ADDITION_INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    private InputView() {
    }

    public static String getUserInput() {
        System.out.println(REQUEST_ADDITION_INPUT_MESSAGE);
        return Console.readLine();
    }
}
