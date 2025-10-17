package calculator.config;

import calculator.controller.CalculateController;
import calculator.view.InputView;
import calculator.view.OutputView;

public class AppConfig {

    private AppConfig() {
    }

    public static CalculateController createController() {
        return new CalculateController(InputView.create(), OutputView.create());
    }
}
