package calculator;

import calculator.controller.CalculateController;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView iv = new InputView();
        OutputView ov = new OutputView();

        CalculateController cc = new CalculateController(iv, ov);
        cc.run();
    }
}
