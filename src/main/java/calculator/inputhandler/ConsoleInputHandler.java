package calculator.inputhandler;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputHandler {

    public String getInput() {

        System.out.println("덧셈할 문자열을 입력해 주세요.");

        return isBlankInput(Console.readLine(), "아무것도 입력하지 않았으셨습니다.");
    }

    private String isBlankInput(String input, String message) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return input;
    }
}
