package calculator.inputhandler;

import calculator.global.ErrorMessage;
import camp.nextstep.edu.missionutils.Console;

import static calculator.global.ErrorMessage.*;

public class ConsoleInputHandler implements InputHandler{

    @Override
    public String getInput() {

        System.out.println("덧셈할 문자열을 입력해 주세요.");

        return isBlankInput(Console.readLine(), NONE_INPUT);
    }

    private String isBlankInput(String input, ErrorMessage errorMessage) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(errorMessage.getMessage());
        }
        return input;
    }
}
