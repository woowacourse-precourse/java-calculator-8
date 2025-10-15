package calculator;

import calculator.controller.CalController;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        CalController controller = new CalController();
        controller.run();
    }
}
