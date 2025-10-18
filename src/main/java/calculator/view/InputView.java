package calculator.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.NoSuchElementException;

public class InputView {
    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해주세요.";

    public static String readInput() {
        System.out.println(INPUT_PROMPT);
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}
