package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String input;

    public InputView() {

    }

    private String printTemplate() {
        return Console.readLine();
    }
}