package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static final String INPUT_VALUE_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public static String inputValue() {
        System.out.println(INPUT_VALUE_MESSAGE);
        return Console.readLine();
    }
}
