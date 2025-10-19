package calculator.interfaces.adapter.inbound;

import calculator.interfaces.adapter.outbound.OutputMessages;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleRequestReader implements RequestReader {
    @Override
    public String prompt() {
        System.out.println(OutputMessages.CALCULATOR_PROMPT_HEADER.message());
        return Console.readLine();
    }
}
