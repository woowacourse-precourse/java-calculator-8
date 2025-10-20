package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Viewer {

    public static final String EMPTY_STRING = "";
    public static final String BLANK_SPACE = "\\s";
    public static final String USER_INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    public static final String RESULT_OUTPUT_MESSAGE = "결과 : ";

    public String getUserInput() {
        System.out.println(USER_INPUT_MESSAGE);
        String userInput = Console.readLine();
        userInput = userInput.replaceAll(BLANK_SPACE, EMPTY_STRING);
        return userInput;
    }

    public void printResult(long result) {
        System.out.println(RESULT_OUTPUT_MESSAGE + result);
    }
}
