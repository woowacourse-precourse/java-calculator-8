package calculator;

import calculator.controller.CalculatorController;

public class Application {
    public static void main(String[] args) {
        // Application에서는 Controller를 호출만 합니다
        CalculatorController calculatorController = new CalculatorController();
        calculatorController.run();
    }
}
