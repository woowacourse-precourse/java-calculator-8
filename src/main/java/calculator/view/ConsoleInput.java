package calculator.view;

import calculator.utils.Validator;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput {

    public String getInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        Validator.validateInput(input);
        return input;
    }

}
