package calculator.view;

import static calculator.util.Constants.INPUT_MESSAGE;
import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String ReadInput() {
        System.out.println(INPUT_MESSAGE);
        return Console.readLine();
    }
}
