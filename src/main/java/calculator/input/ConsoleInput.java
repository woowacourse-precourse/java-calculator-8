package calculator.input;

import calculator.validator.InputValidator;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput {

    public String readOperands() {
        String input = Console.readLine();
        InputValidator.validateInput(input);
        return input;
    }
}
