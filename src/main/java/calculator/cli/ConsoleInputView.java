package calculator.cli;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputView implements InputView {
    @Override
    public String readExpression() {
        return Console.readLine();
    }
}
