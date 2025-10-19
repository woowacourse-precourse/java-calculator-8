package calculator;

import camp.nextstep.edu.missionutils.Console;

public class InputReader {

    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public void printInputMessage() {
        System.out.println(INPUT_MESSAGE);
    }

    public String readInput() {
        return Console.readLine();
    }
}