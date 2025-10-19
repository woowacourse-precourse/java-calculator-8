package calculator.config;

import calculator.controller.CalculatorController;
import calculator.view.View;

public class AppConfig {

    public CalculatorController calculatorController() {
        return new CalculatorController(view());
    }

    public View view() {
        return new View();
    }

}
