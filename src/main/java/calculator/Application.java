package calculator;

import calculator.config.AppConfig;
import calculator.controller.CalculateController;

public class Application {
    public static void main(String[] args) {
        CalculateController calculateController = AppConfig.createController();
        calculateController.start();
    }
}