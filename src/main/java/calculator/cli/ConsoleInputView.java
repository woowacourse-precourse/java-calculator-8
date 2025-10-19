package calculator.cli;

import calculator.application.AddRequest;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputView implements InputView {
    @Override
    public AddRequest readRequest() {
        return new AddRequest(Console.readLine());
    }
}
