package calculator;

import calculator.config.AppConfig;
import calculator.controller.CalculatorController;

public class Application {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        CalculatorController controller = config.calculatorController();
            controller.run();
    }
}
