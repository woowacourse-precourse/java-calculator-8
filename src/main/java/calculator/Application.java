package calculator;

import calculator.controller.CalculatingController;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        OutputView outputView = new OutputView();
        InputView inputView = new InputView();
        CalculatingController controller = new CalculatingController(inputView, outputView);
        controller.run();
    }
}
