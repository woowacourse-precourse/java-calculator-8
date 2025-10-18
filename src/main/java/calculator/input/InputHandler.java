package calculator.input;

import camp.nextstep.edu.missionutils.Console;

/**
 * 사용자 입력을 처리한다.
 * inputForAddition : 덧셈할 문자열을 입력 받기 위한 메소드
 */
public class InputHandler {

    private static final String ADDITION_INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";

    /**
     * "덧셈"을 위한 문자열 입력
     */
    public String inputForAddition() {

        // "덧셈할 문자열을 입력해 주세요."를 출력한다.
        System.out.println(ADDITION_INPUT_PROMPT);

        // 문자열을 입력 받는다.
        String input =  Console.readLine();

        // 입력받은 문자열을 반환한다.
        return input;
    }
}

