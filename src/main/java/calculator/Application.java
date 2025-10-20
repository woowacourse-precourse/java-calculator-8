package calculator;

import calculator.controller.CalculatorController;

public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        CalculatorController controller = appConfig.calculatorController();
        controller.calculate();
    }
}
