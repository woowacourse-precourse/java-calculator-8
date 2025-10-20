package calculator.view;

import camp.nextstep.edu.missionutils.Console;
import calculator.exception.BlankInputException;

public class InputView {
    public String inputString() {
        String line = Console.readLine();
        if (line.isBlank()) {
            throw new BlankInputException("빈값은 허용되지 않습니다.");
        }
        return line;
    }
}
