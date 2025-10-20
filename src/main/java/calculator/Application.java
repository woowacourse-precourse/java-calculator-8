package calculator;

import calculator.common.config.CalculatorAppConfig;
import calculator.controller.CalculatorApplication;

public class Application {
    public static void main(String[] args) {
        CalculatorAppConfig calculatorAppConfig = new CalculatorAppConfig();
        CalculatorApplication calculatorApplication =  calculatorAppConfig.getCalculatorApplication();
        calculatorApplication.run();
    }
}
