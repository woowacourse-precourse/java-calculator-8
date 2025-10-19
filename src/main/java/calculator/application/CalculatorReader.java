package calculator.application;

import camp.nextstep.edu.missionutils.Console;

public class CalculatorReader implements Reader {

    @Override
    public String read() {
        return Console.readLine();
    }
}
