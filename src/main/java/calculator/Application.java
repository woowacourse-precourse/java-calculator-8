package calculator;

import calculator.controller.CalculatingController;
import calculator.service.SeparatingServices;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        OutputView outputView = new OutputView();
        InputView inputView = new InputView();
        SeparatingServices separatingServices = new SeparatingServices();
        CalculatingController controller = new CalculatingController(inputView, outputView, separatingServices);
        controller.run();
    }
}
