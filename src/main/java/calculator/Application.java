package calculator;

import calculator.common.config.CalculatorAppConfig;
import calculator.controller.CalculatorController;

public class Application {
    public static void main(String[] args) {
        CalculatorAppConfig calculatorAppConfig = new CalculatorAppConfig();
        CalculatorController calculatorController =  calculatorAppConfig.getCalculatorApplication();
        calculatorController.run();
    }
}
