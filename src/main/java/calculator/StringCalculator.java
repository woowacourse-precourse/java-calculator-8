package calculator;

import camp.nextstep.edu.missionutils.Console;

public class StringCalculator {
    String userInput;
    String noBlankInput;

    public void getUserInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        this.userInput = Console.readLine();
    }

    public void removeBlank() {
        this.noBlankInput = this.userInput.replaceAll(" ", "");
    }
}