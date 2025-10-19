package calculator.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.NoSuchElementException;

/**
 * 콘솔을 통해 사용자의 입력을 받는 기능을 제공하는 클래스입니다.
 */
public class InputView {
    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해주세요.";

    /**
     * 사용자에게 입력을 받습니다.
     * 빈 문자열이나 null이 입력되면 빈 문자열을 반환합니다.
     *
     * @return 사용자가 입력한 문자열. 빈 문자열이나 null인 경우 빈 문자열이 반활될 수 있습니다.
     */
    public static String readInput() {
        System.out.println(INPUT_PROMPT);
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}
